import {
  IconButton,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Tooltip,
} from "@mui/material";

import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import HistoryIcon from "@mui/icons-material/History";
import CommentIcon from "@mui/icons-material/Comment";

import StatusChip from "./StatusChip";
import PriorityChip from "./PriorityChip";
import TaskStatusMenu from "./TaskStatusMenu";

function TaskTable({
  tasks = [],
  onEdit,
  onDelete,
  onStatusChange,
  onHistory,
  onComments,
}) {
  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Title</TableCell>
            <TableCell>Status</TableCell>
            <TableCell>Priority</TableCell>
            <TableCell>Assigned To</TableCell>
            <TableCell>Due Date</TableCell>
            <TableCell align="center">Actions</TableCell>
          </TableRow>
        </TableHead>

        <TableBody>
          {tasks.length === 0 ? (
            <TableRow>
              <TableCell colSpan={6} align="center">
                No tasks found.
              </TableCell>
            </TableRow>
          ) : (
            tasks.map((task) => (
              <TableRow key={task.id} hover>
                <TableCell>{task.title}</TableCell>

                <TableCell>
                  {onStatusChange ? (
                    <TaskStatusMenu
                      status={task.status}
                      onChange={(status) => onStatusChange(task, status)}
                    />
                  ) : (
                    <StatusChip status={task.status} />
                  )}
                </TableCell>

                <TableCell>
                  <PriorityChip priority={task.priority} />
                </TableCell>

                <TableCell>{task.assignedToName || "-"}</TableCell>

                <TableCell>{task.dueDate || "-"}</TableCell>

                <TableCell align="center">
                  {onEdit && (
                    <Tooltip title="Edit">
                      <IconButton color="primary" onClick={() => onEdit(task)}>
                        <EditIcon />
                      </IconButton>
                    </Tooltip>
                  )}

                  {onDelete && (
                    <Tooltip title="Delete">
                      <IconButton color="error" onClick={() => onDelete(task)}>
                        <DeleteIcon />
                      </IconButton>
                    </Tooltip>
                  )}

                  {onHistory && (
                    <Tooltip title="Activity">
                      <IconButton
                        color="secondary"
                        onClick={() => onHistory(task)}
                      >
                        <HistoryIcon />
                      </IconButton>
                    </Tooltip>
                  )}

                  {onComments && (
                    <Tooltip title="Comments">
                      <IconButton color="info" onClick={() => onComments(task)}>
                        <CommentIcon />
                      </IconButton>
                    </Tooltip>
                  )}
                </TableCell>
              </TableRow>
            ))
          )}
        </TableBody>
      </Table>
    </TableContainer>
  );
}

export default TaskTable;
