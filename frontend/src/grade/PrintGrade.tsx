import React, { useEffect, useState } from "react";
import { Breadcrumbs, Link, Typography, Alert, Grid, Paper, FormControl, InputLabel, Select, MenuItem, Button } from "@mui/material";
import axios from "axios";
import App from "../App";
import { API_ENDPOINT } from "../config";
import { EntityModelGrade, EntityModelStudent, EntityModelModule } from "../api/index";
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer, Line } from 'recharts';
import CompareGrades from "./CompareGrades";

const PrintGrade = () => {
  const [grades, setGrades] = useState<EntityModelGrade[]>([]);
  const [modules, setModules] = useState<EntityModelModule[]>([]);
  const [selectedModule, setSelectedModule] = useState<string>("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [showChart, setShowChart] = useState(false);

  const fetchGrades = async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await axios.get(`${API_ENDPOINT}/grades`);
      const grades = response.data._embedded.grades;
      console.log("Grades fetched:", grades);

      // Fetch student and module data for each grade
      const enrichedGrades = await Promise.all(
        grades.map(async (grade: EntityModelGrade) => {
          try {
            const studentResponse = await axios.get(grade._links.student.href);
            const moduleResponse = await axios.get(grade._links.module.href);
            return {
              ...grade,
              student: studentResponse.data,
              module: moduleResponse.data,
            };
          } catch (err) {
            console.error("Failed to fetch student or module data:", err);
            return grade;
          }
        })
      );

      // Sort grades by student ID
      enrichedGrades.sort((a, b) => (a.student?.id ?? 0) - (b.student?.id ?? 0));

      setGrades(enrichedGrades);
    } catch (err) {
      console.error("Failed to fetch grades:", err);
      setError("Failed to fetch grades");
    } finally {
      setLoading(false);
    }
  };

  const fetchModules = async () => {
    try {
      const response = await axios.get(`${API_ENDPOINT}/modules`);
      const modules = response.data._embedded.modules;
      console.log("Modules fetched:", modules);
      setModules(modules);
    } catch (err) {
      console.error("Failed to fetch modules:", err);
      setError("Failed to fetch modules");
    }
  };

  useEffect(() => {
    fetchGrades();
    fetchModules();
  }, []);

  const handleModuleChange = (event: React.ChangeEvent<{ value: unknown }>) => {
    setSelectedModule(event.target.value as string);
    setShowChart(false); // Reset chart visibility when module changes
  };

  const filteredGrades = selectedModule
    ? grades.filter((grade) => grade.module?.code === selectedModule)
    : grades;

  const handleShowChart = () => {
    setShowChart(true);
  };

  // Prepare data for the histogram
  const histogramData = Array.from({ length: 101 }, (_, i) => ({ bin: i, count: 0 }));
  filteredGrades.forEach((grade) => {
    const score = grade.score ?? 0;
    if (score >= 0 && score <= 100) {
      histogramData[score].count += 1;
    }
  });

  // Calculate statistics
  const scores = filteredGrades.map((grade) => grade.score ?? 0);
  const sampleSize = scores.length;
  const mean = scores.reduce((a, b) => a + b, 0) / sampleSize;
  const median = scores.sort((a, b) => a - b)[Math.floor(sampleSize / 2)];
  const mode = scores.sort((a, b) =>
    scores.filter(v => v === a).length - scores.filter(v => v === b).length
  ).pop();
  const variance = scores.reduce((a, b) => a + Math.pow(b - mean, 2), 0) / sampleSize;
  const stdDev = Math.sqrt(variance);

  // Prepare data for the normal distribution curve
  const normalDistributionData = Array.from({ length: 101 }, (_, i) => {
    const x = i;
    const y = (1 / (stdDev * Math.sqrt(2 * Math.PI))) * Math.exp(-Math.pow(x - mean, 2) / (2 * Math.pow(stdDev, 2)));
    return { x, y: y * sampleSize * 10 }; // Scale y for better visualization
  });

  return (
    <App>
      <Breadcrumbs sx={{ marginBottom: "30px" }}>
        <Link underline="hover" color="inherit" href="/">
          Home
        </Link>
        <Typography sx={{ color: "text.primary" }}>Grades Distribution</Typography>
      </Breadcrumbs>
      <Paper style={{ padding: "20px" }}>
        {error && <Alert severity="error">{error}</Alert>}
        <FormControl fullWidth style={{ marginBottom: "20px" }}>
          <InputLabel id="module-select-label">Select Module</InputLabel>
          <Select
            labelId="module-select-label"
            value={selectedModule}
            onChange={handleModuleChange}
          >
            {modules.map((module) => (
              <MenuItem key={module.code} value={module.code}>
                {module.code} - {module.name}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
        <Button variant="contained" color="primary" onClick={handleShowChart} disabled={!selectedModule}>
          Show Diagram
        </Button>
        {!error && filteredGrades.length > 0 && (
          <Grid container>
            <Grid item xs={4}>
              <strong>Student</strong>
            </Grid>
            <Grid item xs={4}>
              <strong>Module</strong>
            </Grid>
            <Grid item xs={4}>
              <strong>Grade</strong>
            </Grid>
            {filteredGrades.map((grade) => (
              <Grid key={grade.id} container style={{ padding: "10px 0" }}>
                <Grid item xs={4}>
                  {grade.student && `${grade.student.firstName} ${grade.student.lastName} (${grade.student.id})`}
                </Grid>
                <Grid item xs={4}>
                  {grade.module && `${grade.module.code} ${grade.module.name}`}
                </Grid>
                <Grid item xs={4}>
                  {grade.score}
                </Grid>
              </Grid>
            ))}
          </Grid>
        )}
        {!error && filteredGrades.length === 0 && (
          <Alert severity="warning" style={{ marginTop: "20px" }}>
            No grades found for the selected module.
          </Alert>
        )}
        {showChart && (
          <>
            <ResponsiveContainer width="100%" height={400}>
              <BarChart data={histogramData}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="bin" name="Score" domain={[0, 100]} />
                <YAxis name="Count" />
                <Tooltip />
                <Legend />
                <Bar dataKey="count" fill="#8884d8" />
                <Line type="monotone" dataKey="y" data={normalDistributionData} stroke="#ff7300" dot={false} />
              </BarChart>
            </ResponsiveContainer>
            <Typography variant="h6">Statistics</Typography>
            <Typography>Sample Size: {sampleSize}</Typography>
            <Typography>Mean: {mean.toFixed(2)}</Typography>
            <Typography>Median: {median}</Typography>
            <Typography>Mode: {mode}</Typography>
            <Typography>Standard Deviation: {stdDev.toFixed(2)}</Typography>
          </>
        )}
      </Paper>
      <Paper style={{ padding: "20px", marginTop: "20px" }}>
        <Typography variant="h6">Compare Grades Across Modules</Typography>
        <CompareGrades grades={grades} modules={modules} />
      </Paper>
    </App>
  );
};

export default PrintGrade;