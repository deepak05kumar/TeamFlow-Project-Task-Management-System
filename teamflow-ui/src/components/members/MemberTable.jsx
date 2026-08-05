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

function MemberTable({ members, onEdit, onDelete }) {
  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Name</TableCell>
            <TableCell>Email</TableCell>
            <TableCell>Role</TableCell>
            <TableCell>Joined</TableCell>
            <TableCell align="center">Actions</TableCell>
          </TableRow>
        </TableHead>

        <TableBody>
          {members.map((member) => (
            <TableRow key={member.id} hover>
              <TableCell>{member.name}</TableCell>

              <TableCell>{member.email}</TableCell>

              <TableCell>{member.projectRole}</TableCell>

              <TableCell>
                {new Date(member.joinedAt).toLocaleDateString()}
              </TableCell>

              <TableCell align="center">
                <Tooltip title="Change Role">
                  <IconButton color="primary" onClick={() => onEdit(member)}>
                    <EditIcon />
                  </IconButton>
                </Tooltip>

                <Tooltip title="Remove Member">
                  <IconButton color="error" onClick={() => onDelete(member)}>
                    <DeleteIcon />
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

export default MemberTable;
