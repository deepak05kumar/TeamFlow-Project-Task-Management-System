import { useEffect, useState } from "react";
import { Box, CircularProgress, Pagination, Typography } from "@mui/material";

import { getMyTasks } from "../../api/myTaskApi";
import TaskTable from "../../components/tasks/TaskTable";

function MyTasks() {
  const [tasks, setTasks] = useState([]);
  const [page, setPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);
  const [loading, setLoading] = useState(false);

  const loadTasks = async (pageNumber = 1) => {
    setLoading(true);

    try {
      const response = await getMyTasks({
        page: pageNumber - 1,
        size: 10,
        sortBy: "createdAt",
        sortDir: "desc",
      });

      setTasks(response.data.content);
      setTotalPages(response.data.totalPages);
    } catch (err) {
      console.error(err);
      setTasks([]);
      setTotalPages(1);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadTasks(page);
  }, [page]);

  return (
    <Box>
      <Typography variant="h4" mb={3}>
        My Tasks
      </Typography>

      {loading ? (
        <CircularProgress />
      ) : (
        <>
          <TaskTable tasks={tasks} />

          {totalPages > 1 && (
            <Box display="flex" justifyContent="center" mt={3}>
              <Pagination
                page={page}
                count={totalPages}
                onChange={(_, value) => setPage(value)}
              />
            </Box>
          )}
        </>
      )}
    </Box>
  );
}

export default MyTasks;
