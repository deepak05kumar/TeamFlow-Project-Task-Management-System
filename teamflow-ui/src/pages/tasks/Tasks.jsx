import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";

import {
  Alert,
  Box,
  Button,
  CircularProgress,
  Pagination,
  Snackbar,
  Typography,
} from "@mui/material";

import MuiAlert from "@mui/material/Alert";
import AddIcon from "@mui/icons-material/Add";

import {
  getTasks,
  createTask,
  updateTask,
  deleteTask,
  updateTaskStatus,
  getTaskActivities,
} from "../../api/taskApi";

import { getProjectMembers } from "../../api/projectMemberApi";
import TaskCommentsDialog from "../../components/comments/TaskCommentsDialog";

import TaskTable from "../../components/tasks/TaskTable";
import TaskDialog from "../../components/tasks/TaskDialog";
// import { updateTaskStatus } from "../../api/taskApi";
import TaskFilters from "../../components/tasks/TaskFilters";

import DeleteTaskDialog from "../../components/tasks/DeleteTaskDialog";
import TaskActivityDialog from "../../components/tasks/TaskActivityDialog";

const EMPTY_FORM = {
  title: "",
  description: "",
  priority: "MEDIUM",
  dueDate: "",
  assignedToUserId: "",
};

function Tasks() {
  const { projectId } = useParams();
  const [deleteOpen, setDeleteOpen] = useState(false);
  const [activities, setActivities] = useState([]);
  const [activityOpen, setActivityOpen] = useState(false);
  const [commentDialogOpen, setCommentDialogOpen] = useState(false);
  const [selectedCommentTask, setSelectedCommentTask] = useState(null);

  const handleComments = (task) => {
    setSelectedCommentTask(task);
    setCommentDialogOpen(true);
  };

  const openActivityDialog = async (task) => {
    try {
      const response = await getTaskActivities(projectId, task.id);

      setActivities(response.data);

      setActivityOpen(true);
    } catch (err) {
      console.log(err);
      console.log(err.response);
      console.log(err.response?.data);

      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Unable to load activity.",
      });
    }
  };

  const openEditDialog = (task) => {
    setSelectedTask(task);

    setForm({
      title: task.title,
      description: task.description || "",
      priority: task.priority,
      dueDate: task.dueDate || "",
      assignedToUserId: task.assignedToUserId || "",
    });

    setDialogOpen(true);
  };

  const handleStatusChange = async (task, status) => {
    try {
      await updateTaskStatus(projectId, task.id, status);

      loadTasks(page);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Task status updated.",
      });
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Status update failed.",
      });
    }
  };

  const openDeleteDialog = (task) => {
    setSelectedTask(task);
    setDeleteOpen(true);
  };

  const handleDelete = async () => {
    try {
      await deleteTask(projectId, selectedTask.id);

      setDeleteOpen(false);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Task deleted successfully.",
      });

      loadTasks(page);
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Delete failed.",
      });
    }
  };

  const [filters, setFilters] = useState({
    search: "",
    status: "",
    priority: "",
    assignedToUserId: "",
  });

  const [tasks, setTasks] = useState([]);
  const [members, setMembers] = useState([]);

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [page, setPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);

  const [dialogOpen, setDialogOpen] = useState(false);

  const [selectedTask, setSelectedTask] = useState(null);

  const [form, setForm] = useState(EMPTY_FORM);

  const [snackbar, setSnackbar] = useState({
    open: false,
    severity: "success",
    message: "",
  });

  const loadTasks = async (pageNumber = 1) => {
    try {
      setLoading(true);

      const response = await getTasks(projectId, {
        page: pageNumber - 1,
        size: 10,
        sortBy: "createdAt",
        sortDir: "desc",

        search: filters.search || undefined,
        status: filters.status || undefined,
        priority: filters.priority || undefined,
        assignedToUserId: filters.assignedToUserId || undefined,
      });

      setTasks(response.data.content);
      setTotalPages(response.data.totalPages);
    } catch (err) {
      setError(err.response?.data?.message || "Failed to load tasks.");
    } finally {
      setLoading(false);
    }
  };

  const loadMembers = async () => {
    try {
      const response = await getProjectMembers(projectId);
      setMembers(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    loadTasks(page);
     loadMembers();
  }, [projectId, page, filters]);

  const openCreateDialog = () => {
    setSelectedTask(null);
    setForm(EMPTY_FORM);
    setDialogOpen(true);
  };

  const handleFilterChange = (e) => {
    const { name, value } = e.target;

    setPage(1);

    setFilters((prev) => ({
      ...prev,
      [name]: value,
    }));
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
      const payload = {
        ...form,
        assignedToUserId:
          form.assignedToUserId === "" ? null : Number(form.assignedToUserId),
      };

      if (selectedTask) {
        await updateTask(projectId, selectedTask.id, payload);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Task updated successfully.",
        });
      } else {
        await createTask(projectId, payload);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Task created successfully.",
        });
      }

      setDialogOpen(false);

      loadTasks(page);
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Operation failed.",
      });
    }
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
          Project Tasks
        </Typography>

        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={openCreateDialog}
        >
          New Task
        </Button>
      </Box>

      <TaskFilters
        filters={filters}
        members={members}
        onChange={handleFilterChange}
      />

      <TaskTable
        tasks={tasks}
        onEdit={openEditDialog}
        onDelete={openDeleteDialog}
        onStatusChange={handleStatusChange}
        onHistory={openActivityDialog}
        onComments={handleComments}
      />

      <Box mt={3} display="flex" justifyContent="center">
        <Pagination
          page={page}
          count={totalPages}
          color="primary"
          onChange={(event, value) => setPage(value)}
        />
      </Box>

      <TaskDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSave={handleSave}
        form={form}
        onChange={handleChange}
        members={members}
        editing={Boolean(selectedTask)}
      />

      <DeleteTaskDialog
        open={deleteOpen}
        onClose={() => setDeleteOpen(false)}
        onConfirm={handleDelete}
        task={selectedTask}
      />

      <TaskCommentsDialog
        open={commentDialogOpen}
        onClose={() => {
          setCommentDialogOpen(false);
          setSelectedCommentTask(null);
        }}
        projectId={Number(projectId)}
        task={selectedCommentTask}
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
        <MuiAlert severity={snackbar.severity} variant="filled">
          {snackbar.message}
        </MuiAlert>
      </Snackbar>

      <TaskActivityDialog
        open={activityOpen}
        onClose={() => setActivityOpen(false)}
        activities={activities}
      />
    </>
  );
}

export default Tasks;
