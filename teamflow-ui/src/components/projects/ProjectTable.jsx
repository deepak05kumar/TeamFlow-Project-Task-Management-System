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

import GroupIcon from "@mui/icons-material/Group";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import AssignmentIcon from "@mui/icons-material/Assignment";

function ProjectTable({ projects, onTasks, onMembers, onEdit, onDelete }) {
  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Name</TableCell>
            <TableCell>Description</TableCell>
            <TableCell>Created By</TableCell>
            <TableCell>Created At</TableCell>
            <TableCell align="center">Actions</TableCell>
          </TableRow>
        </TableHead>

        <TableBody>
          {projects.map((project) => (
            <TableRow key={project.id} hover>
              <TableCell>{project.name}</TableCell>

              <TableCell>{project.description || "-"}</TableCell>

              <TableCell>{project.createdByName}</TableCell>

              <TableCell>
                {new Date(project.createdAt).toLocaleDateString()}
              </TableCell>

              <TableCell align="center">
                <Tooltip title="Members">
                  <IconButton
                    color="secondary"
                    onClick={() => onMembers(project)}
                  >
                    <GroupIcon />
                  </IconButton>
                </Tooltip>

                <Tooltip title="Edit">
                  <IconButton color="primary" onClick={() => onEdit(project)}>
                    <EditIcon />
                  </IconButton>
                </Tooltip>

                <Tooltip title="Delete">
                  <IconButton color="error" onClick={() => onDelete(project)}>
                    <DeleteIcon />
                  </IconButton>
                </Tooltip>
                <Tooltip title="Tasks">
                  <IconButton color="primary" onClick={() => onTasks(project)}>
                    <AssignmentIcon />
                  </IconButton>
                </Tooltip>
              </TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </TableContainer>
  );
}

export default ProjectTable;
