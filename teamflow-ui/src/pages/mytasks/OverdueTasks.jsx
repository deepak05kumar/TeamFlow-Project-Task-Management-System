import { useEffect, useState } from "react";
import { Box, CircularProgress, Typography } from "@mui/material";

import { getOverdueTasks } from "../../api/myTaskApi";
import TaskTable from "../../components/tasks/TaskTable";

function OverdueTasks() {
  const [tasks, setTasks] = useState([]);
  const [loading, setLoading] = useState(false);

  const loadTasks = async () => {
    setLoading(true);

    try {
      const response = await getOverdueTasks();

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
      <Typography variant="h4" mb={3}>
        Overdue Tasks
      </Typography>

      {loading ? <CircularProgress /> : <TaskTable tasks={tasks} />}
    </Box>
  );
}

export default OverdueTasks;
