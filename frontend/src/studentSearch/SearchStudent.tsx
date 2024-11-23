import React from "react";
import { Breadcrumbs, Typography, TextField, Button, List, ListItem, ListItemText, Alert } from "@mui/material";
import App from "../App.tsx";
import { getStudentInfo } from "../api/studentSearch.ts";
import {EntityModelStudent} from "../api";

function SearchStudents() {
    const [searchQuery, setSearchQuery] = React.useState("");
    const [student, setStudent] = React.useState<EntityModelStudent | null>(null);
    const [error, setError] = React.useState<string | null>(null);

    const handleSearch = () => {
        getStudentInfo(Number(searchQuery))
            .then((data) => {
                setStudent(data);
                setError(null);
            })
            .catch((error) => {
                setError("Error: " + error.response?.status + " " + error.response?.statusText);
                setStudent(null);
            });
    };

    return (
        <App>
            <Breadcrumbs>
                <Typography sx={{ color: "text.primary" }}>Search Students</Typography>
            </Breadcrumbs>
            <TextField
                label="Search Students by ID"
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                fullWidth
                margin="normal"
            />
            <Button variant="contained" color="primary" onClick={handleSearch}>
                Search
            </Button>
            {error && <Alert severity="error">{error}</Alert>}
            {student && (
                <List>
                    <ListItem>
                        <ListItemText primary={`${student.firstName} ${student.lastName}`} secondary={student.email} />
                    </ListItem>
                </List>
            )}
        </App>
    );
}

export default SearchStudents;
