import React from "react";
import axios from "axios";
import { Paper, TextField, Button, Typography, Alert, Grid } from "@mui/material";
import { EntityModelStudent } from "../api/entityModelStudent";
import { API_ENDPOINT } from "../config";

function AddStudent(props: { update: Function }) {
  const [student, setStudent] = React.useState<EntityModelStudent>({});
  const [error, setError] = React.useState<string>();

  function request() {
    axios
      .post(`${API_ENDPOINT}/students`, student)
      .then(() => {
        props.update();
      })
      .catch((error) => {
        setError(error.message);
      });
  }

  return (
    <Paper sx={{ padding: "30px", marginBottom: "30px" }}>
      <Typography variant="h5">Add Student</Typography>
      <br />
      <Grid container spacing={2}>
      <Grid item xs={4}>
        <TextField
            fullWidth
            label="Student ID"
            onChange={(e) => {
              setStudent({ ...student, id: Number(e.target.value) });
            }}
          />
        </Grid>
        <Grid item xs={4}>
          <TextField
            fullWidth
            label="Username"
            onChange={(e) => {
              setStudent({ ...student, username: e.target.value });
            }}
          />
        </Grid>
        <Grid item xs={4}>
          <TextField
            fullWidth
            label="Email"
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
            onChange={(e) => {
              setStudent({ ...student, firstName: e.target.value });
            }}
          />
        </Grid>
        <Grid item xs={6}>
          <TextField
            fullWidth
            label="Last Name"
            onChange={(e) => {
              setStudent({ ...student, lastName: e.target.value });
            }}
          />
        </Grid>
      </Grid>
      <br />
      <Button onClick={request}>Add</Button>
      <br />
      <br />
      {error && <Alert severity="error">{error}</Alert>}
    </Paper>
  );
}

export default AddStudent;
