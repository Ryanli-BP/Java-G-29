import React from "react";
import axios from "axios";
import {
  Paper,
  Button,
  Typography,
  Select,
  MenuItem,
  TextField,
  Alert,
  Grid,
  FormControl,
  InputLabel,
} from "@mui/material";
import { EntityModelStudent } from "../api/entityModelStudent";
import { API_ENDPOINT } from "../config";

function UpdateStudent(props: { update: Function }) {
  const [student, setStudent] = React.useState<EntityModelStudent>({});
  const [students, setStudents] = React.useState<EntityModelStudent[]>([]);
  const [error, setError] = React.useState<string>();

  React.useEffect(() => {
    axios
      .get(`${API_ENDPOINT}/students`)
      .then((response) => {
        setStudents(response.data._embedded.students);
      })
      .catch((error) => {
        setError(error.message);
      });
  }, []);

  function request() {
    axios
      .put(`${API_ENDPOINT}/students/${student.id}`, student)
      .then(() => {
        props.update();
      })
      .then(() => {
        axios
          .get(`${API_ENDPOINT}/students`)
          .then((response) => {
            setStudents(response.data._embedded.students);
          })
          .catch((error) => {
            setError(error.message);
          });
      })
      .catch((error) => {
        setError(error.message);
      });
  }

  return (
    <Paper sx={{ padding: "30px" }}>
      <Typography variant="h5">Update Student</Typography>
      <br />
      <Grid container spacing={2}>
        <Grid item xs={4}>
          <FormControl fullWidth>
            <InputLabel id="select-student-label">Student ID</InputLabel>
            <Select
              labelId="select-student-label"
              value={student.id ?? ""}
              onChange={(e) => {
                const selectedStudent = students.find((s) => s.id === e.target.value);
                if (selectedStudent) {
                  setStudent(selectedStudent);
                }
              }}
              label="Student ID"
            >
              {students.map((s) => (
                <MenuItem key={s.id} value={s.id}>
                  {`${s.firstName} ${s.lastName} (${s.id})`}
                </MenuItem>
              ))}
            </Select>
          </FormControl>
        </Grid>
        <Grid item xs={4}>
          <TextField
            fullWidth
            label="Username"
            value={student.username ?? ""}
            onChange={(e) => {
              setStudent({ ...student, username: e.target.value });
            }}
          />
        </Grid>
        <Grid item xs={4}>
          <TextField
            fullWidth
            label="Email"
            value={student.email ?? ""}
            onChange={(e) => {
              setStudent({ ...student, email: e.target.value });
            }}
          />
        </Grid>
      </Grid>
      <br />
      <Grid container spacing={2}>
        <Grid item xs={6}>
          <TextField
            fullWidth
            label="First Name"
            value={student.firstName ?? ""}
            onChange={(e) => {
              setStudent({ ...student, firstName: e.target.value });
            }}
          />
        </Grid>
        <Grid item xs={6}>
          <TextField
            fullWidth
            label="Last Name"
            value={student.lastName ?? ""}
            onChange={(e) => {
              setStudent({ ...student, lastName: e.target.value });
            }}
          />
        </Grid>
      </Grid>
      <br />
      <Button onClick={request}>Update</Button>
      <br />
      <br />
      {error && <Alert severity="error">{error}</Alert>}
    </Paper>
  );
}

export default UpdateStudent;
