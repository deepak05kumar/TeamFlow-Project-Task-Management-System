import { useEffect, useState } from "react";
import { Alert, Box, CircularProgress, Grid, Typography } from "@mui/material";

import { getDashboard } from "../../api/dashboardApi";
import StatCard from "../../components/dashboard/StatCard";

function Dashboard() {
  const [dashboard, setDashboard] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    async function fetchDashboard() {
      try {
        const response = await getDashboard();
        setDashboard(response.data);
      } catch (err) {
        setError(err.response?.data?.message ?? "Failed to load dashboard.");
      } finally {
        setLoading(false);
      }
    }

    fetchDashboard();
  }, []);

  if (loading) {
    return (
      <Box sx={{ display: "flex", justifyContent: "center", mt: 5 }}>
        <CircularProgress />
      </Box>
    );
  }

  if (error) {
    return <Alert severity="error">{error}</Alert>;
  }

  return (
    <>
      <Typography variant="h4" fontWeight="bold" sx={{ mb: 4 }}>
        Dashboard
      </Typography>

      <Grid container spacing={3}>
        <Grid size={{ xs: 12, sm: 6, lg: 4 }}>
          <StatCard title="Projects" value={dashboard.totalProjects} />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 4 }}>
          <StatCard
            title="Assigned Tasks"
            value={dashboard.totalAssignedTasks}
          />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 4 }}>
          <StatCard title="Overdue Tasks" value={dashboard.overdueTasks} />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 3 }}>
          <StatCard title="To Do" value={dashboard.todoTasks} />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 3 }}>
          <StatCard title="In Progress" value={dashboard.inProgressTasks} />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 3 }}>
          <StatCard title="In Review" value={dashboard.inReviewTasks} />
        </Grid>

        <Grid size={{ xs: 12, sm: 6, lg: 3 }}>
          <StatCard title="Done" value={dashboard.doneTasks} />
        </Grid>
      </Grid>
    </>
  );
}

export default Dashboard;
