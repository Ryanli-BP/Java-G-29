import React, { useState } from "react";
import axios from "axios";
import { Paper, TextField, Button, Typography, Alert, Grid, Breadcrumbs, Container, Table, TableBody, TableCell, TableContainer, TableHead, TableRow } from "@mui/material";
import { Link } from "react-router-dom";
import { EntityModelStudent } from "../api/entityModelStudent";
import { EntityModelGrade } from "../api/entityModelGrade";
import { API_ENDPOINT } from "../config";

function SearchStudent() {
  const [studentId, setStudentId] = useState<string>("");
  const [student, setStudent] = useState<EntityModelStudent | null>(null);
  const [grades, setGrades] = useState<EntityModelGrade[]>([]);
  const [modules, setModules] = useState<{ [key: string]: string }>({});
  const [error, setError] = useState<string | null>(null);

  const handleSearch = () => {
    axios
      .get(`${API_ENDPOINT}/students/${studentId}`)
      .then((response) => {
        setStudent(response.data);
        setError(null);
        return axios.get(`${API_ENDPOINT}/students/${studentId}/grades`);
      })
      .then((response) => {
        const grades = response.data._embedded.grades;
        setGrades(grades);
        const modulePromises = grades.map((grade: EntityModelGrade) =>
          axios.get(grade._links.module.href).then((res) => ({
            gradeId: grade.id,
            moduleId: grade.module?.code,
            moduleName: res.data.name,
          }))
        );
        return Promise.all(modulePromises);
      })
      .then((modules) => {
        const modulesMap: { [key: string]: string } = {};
        modules.forEach((module) => {
          modulesMap[module.gradeId] = module.moduleName;
        });
        setModules(modulesMap);
      })
      .catch((error) => {
        console.error(error);
        setError("Student not found or failed to load data");
        setStudent(null);
        setGrades([]);
        setModules({});
      });
  };

  const calculateAverageGrade = () => {
    if (grades.length === 0) return 0;
    const total = grades.reduce((sum, grade) => sum + (grade.score || 0), 0);
    return total / grades.length;
  };

  const getClassification = (averageGrade: number) => {
    if (averageGrade >= 70) return "First Class";
    if (averageGrade >= 60) return "Upper Second";
    if (averageGrade >= 50) return "Lower Second";
    if (averageGrade >= 40) return "Third Class";
    return "Fail";
  };

  const getPassFail = (score: number) => {
    return score >= 40 ? "Pass" : "Fail";
  };

  const countFails = () => {
    return grades.filter((grade) => grade.score < 40).length;
  };

  return (
    <Container>
      <Breadcrumbs aria-label="breadcrumb">
        <Link to="/">Home</Link>
        <Typography color="textPrimary">Search Students</Typography>
      </Breadcrumbs>
      <Paper sx={{ padding: "30px", marginTop: "20px" }}>
        <Typography variant="h5">Search Student</Typography>
        <br />
        <TextField
          fullWidth
          label="Student ID"
          value={studentId}
          onChange={(e) => setStudentId(e.target.value)}
        />
        <br />
        <br />
        <Button variant="contained" color="primary" onClick={handleSearch}>
          Search
        </Button>
        <br />
        <br />
        {error && <Alert severity="error">{error}</Alert>}
        {student && (
          <Grid container spacing={2}>
            <Grid item xs={6}>
              <Typography>First Name: {student.firstName}</Typography>
            </Grid>
            <Grid item xs={6}>
              <Typography>Last Name: {student.lastName}</Typography>
            </Grid>
            <Grid item xs={6}>
              <Typography>Username: {student.username}</Typography>
            </Grid>
            <Grid item xs={6}>
              <Typography>Email: {student.email}</Typography>
            </Grid>
            <Grid item xs={12}>
              <Typography variant="h6">Grades:</Typography>
              {grades.length > 0 ? (
                <>
                  <TableContainer component={Paper}>
                    <Table>
                      <TableHead>
                        <TableRow>
                          <TableCell>Module</TableCell>
                          <TableCell align="right">Score</TableCell>
                          <TableCell align="right">Pass/Fail</TableCell>
                        </TableRow>
                      </TableHead>
                      <TableBody>
                        {grades.map((grade) => (
                          <TableRow key={grade.id}>
                            <TableCell component="th" scope="row">
                              {modules[grade.id] || grade.module?.code}
                            </TableCell>
                            <TableCell align="right">{grade.score}</TableCell>
                            <TableCell align="right">{getPassFail(grade.score)}</TableCell>
                          </TableRow>
                        ))}
                      </TableBody>
                    </Table>
                  </TableContainer>
                  <Typography variant="h6">
                    Average Grade: {calculateAverageGrade().toFixed(2)}
                  </Typography>
                  <Typography variant="h6">
                    Classification: {getClassification(calculateAverageGrade())}
                  </Typography>
                  {countFails() >= 2 && (
                    <Typography variant="h6" color="error">
                      Actions required: Resit/Retake
                    </Typography>
                  )}
                </>
              ) : (
                <Typography>No grades available</Typography>
              )}
            </Grid>
          </Grid>
        )}
      </Paper>
    </Container>
  );
}

export default SearchStudent;