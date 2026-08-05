import {
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
} from "@mui/material";

function TaskActivityTable({ activities }) {
  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Date</TableCell>
            <TableCell>User</TableCell>
            <TableCell>Activity</TableCell>
            <TableCell>Description</TableCell>
            <TableCell>Old Value</TableCell>
            <TableCell>New Value</TableCell>
          </TableRow>
        </TableHead>

        <TableBody>
          {activities.map((activity) => (
            <TableRow key={activity.id}>
              <TableCell>
                {new Date(activity.createdAt).toLocaleString()}
              </TableCell>

              <TableCell>{activity.performedByName}</TableCell>

              <TableCell>{activity.activityType}</TableCell>

              <TableCell>{activity.description}</TableCell>

              <TableCell>{activity.oldValue || "-"}</TableCell>

              <TableCell>{activity.newValue || "-"}</TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </TableContainer>
  );
}

export default TaskActivityTable;
