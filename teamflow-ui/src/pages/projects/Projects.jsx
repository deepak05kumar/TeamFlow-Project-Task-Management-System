import { useEffect, useState } from "react";
import {
  Alert,
  Box,
  Button,
  CircularProgress,
  Snackbar,
  Typography,
} from "@mui/material";

import AddIcon from "@mui/icons-material/Add";
import { useNavigate } from "react-router-dom";

import {
  createProject,
  deleteProject,
  getProjects,
  updateProject,
} from "../../api/projectApi";

import ProjectTable from "../../components/projects/ProjectTable";
import ProjectDialog from "../../components/projects/ProjectDialog";
import DeleteProjectDialog from "../../components/projects/DeleteProjectDialog";

const EMPTY_FORM = {
  name: "",
  description: "",
};

function Projects() {
  const [projects, setProjects] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [dialogOpen, setDialogOpen] = useState(false);
  const [deleteOpen, setDeleteOpen] = useState(false);

  const [selectedProject, setSelectedProject] = useState(null);

  const [form, setForm] = useState(EMPTY_FORM);

  const [snackbar, setSnackbar] = useState({
    open: false,
    message: "",
    severity: "success",
  });

  const loadProjects = async () => {
    try {
      const response = await getProjects();
      setProjects(response.data);
    } catch (err) {
      setError(err.response?.data?.message || "Failed to load projects.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadProjects();
  }, []);

  const openCreateDialog = () => {
    setSelectedProject(null);
    setForm(EMPTY_FORM);
    setDialogOpen(true);
  };

  const openEditDialog = (project) => {
    setSelectedProject(project);

    setForm({
      name: project.name,
      description: project.description ?? "",
    });

    setDialogOpen(true);
  };

  const handleChange = (e) => {
    const { name, value } = e.target;

    setForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSave = async () => {
    try {
      if (selectedProject) {
        await updateProject(selectedProject.id, form);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Project updated successfully.",
        });
      } else {
        await createProject(form);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Project created successfully.",
        });
      }

      setDialogOpen(false);

      loadProjects();
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Operation failed.",
      });
    }
  };

  const openDeleteDialog = (project) => {
    setSelectedProject(project);
    setDeleteOpen(true);
  };

  const handleDelete = async () => {
    try {
      await deleteProject(selectedProject.id);

      setDeleteOpen(false);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Project deleted successfully.",
      });

      loadProjects();
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Delete failed.",
      });
    }
  };

  const navigate = useNavigate();
  const openMembers = (project) => {
    navigate(`/projects/${project.id}/members`);
  };

  const openTasks = (project) => {
    navigate(`/projects/${project.id}/tasks`);
  };

  if (loading) {
    return <CircularProgress />;
  }

  if (error) {
    return <Alert severity="error">{error}</Alert>;
  }

  return (
    <>
      <Box
        display="flex"
        justifyContent="space-between"
        alignItems="center"
        mb={3}
      >
        <Typography variant="h4" fontWeight="bold">
          Projects
        </Typography>

        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={openCreateDialog}
        >
          New Project
        </Button>
      </Box>

      <ProjectTable
        projects={projects}
        onTasks={openTasks}
        onMembers={openMembers}
        onEdit={openEditDialog}
        onDelete={openDeleteDialog}
      />

      <ProjectDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSave={handleSave}
        project={selectedProject}
        form={form}
        onChange={handleChange}
      />

      <DeleteProjectDialog
        open={deleteOpen}
        onClose={() => setDeleteOpen(false)}
        onConfirm={handleDelete}
        project={selectedProject}
      />

      <Snackbar
        open={snackbar.open}
        autoHideDuration={3000}
        onClose={() =>
          setSnackbar((prev) => ({
            ...prev,
            open: false,
          }))
        }
      >
        <Alert severity={snackbar.severity}>{snackbar.message}</Alert>
      </Snackbar>
    </>
  );
}

export default Projects;
