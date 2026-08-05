import { useEffect, useState } from "react";
import {
  Box,
  CircularProgress,
  Typography,
} from "@mui/material";

import { getDueSoonTasks } from "../../api/myTaskApi";
import TaskTable from "../../components/tasks/TaskTable";

function DueSoonTasks() {
  const [tasks, setTasks] = useState([]);
  const [loading, setLoading] = useState(false);

  const loadTasks = async () => {
    setLoading(true);

    try {
      const response = await getDueSoonTasks();

      setTasks(response.data);
    } catch (err) {
      console.error(err);
      setTasks([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadTasks();
  }, []);

  return (
    <Box>
      <Typography
        variant="h4"
        mb={3}
      >
        Due Soon Tasks
      </Typography>

      {loading ? (
        <CircularProgress />
      ) : (
        <TaskTable tasks={tasks} />
      )}
    </Box>
  );
}

export default DueSoonTasks;