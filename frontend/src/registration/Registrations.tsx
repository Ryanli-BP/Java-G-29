import React from "react";
import axios from "axios";
import { Breadcrumbs, Link, Typography, Alert, Grid } from "@mui/material";
import App from "../App.tsx";
import { EntityModelRegistration, EntityModelStudent, EntityModelModule } from "../api/index";
import { API_ENDPOINT } from "../config.ts";
import AddRegistration from "./AddRegistration.tsx";

function RegistrationRow(props: { registration: EntityModelRegistration }) {
    const { registration } = props;
    const [student, setStudent] = React.useState<EntityModelStudent>();
    const [module, setModule] = React.useState<EntityModelModule>();

    React.useEffect(() => {
        axios
            .get(registration._links!.module!.href!)
            .then((response) => setModule(response.data));

        axios
            .get(registration._links!.student!.href!)
            .then((response) => setStudent(response.data));
    }, [registration]);

    return (
        <Grid key={registration.id} container style={{ padding: "10px 0" }}>
            <Grid item xs={4}>
                {student && `${student.firstName} ${student.lastName} (${student.id})`}
            </Grid>
            <Grid item xs={4}>
                {module && `${module.code} ${module.name}`}
            </Grid>
        </Grid>
    );
}

function Registrations() {
    const [registrations, setRegistrations] = React.useState<EntityModelRegistration[]>([]);
    const [error, setError] = React.useState<string>();

    React.useEffect(() => {
        updateRegistrations();
    }, []);

    function updateRegistrations() {
        axios
            .get(`${API_ENDPOINT}/registrations`)
            .then((response) => {
                setRegistrations(response.data._embedded.registrations);
            })
            .catch((response) => {
                setError(response.message);
            });
    }

    return (
        <App>
            <Breadcrumbs sx={{ marginBottom: "30px" }}>
                <Link underline="hover" color="inherit" href="/">
                    Home
                </Link>
                <Typography sx={{ color: "text.primary" }}>Registrations</Typography>
            </Breadcrumbs>
            {error && <Alert color="error">{error}</Alert>}
            {!error && registrations.length < 1 && <Alert color="warning">No registrations</Alert>}
            {registrations.length > 0 && (
                <>
                    <Grid container style={{ padding: "10px 0" }}>
                        <Grid item xs={4}>
                            Student
                        </Grid>
                        <Grid item xs={4}>
                            Module
                        </Grid>
                    </Grid>
                    {registrations.map((r) => {
                        return <RegistrationRow registration={r} />;
                    })}
                </>
            )}
            <br />
            <br />
            <AddRegistration update={updateRegistrations} />
        </App>
    );
}

export default Registrations;
