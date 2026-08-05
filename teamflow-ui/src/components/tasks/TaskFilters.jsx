import {
  Box,
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  TextField,
} from "@mui/material";

function TaskFilters({
  filters,
  members = [],
  onChange,
  showAssigneeFilter = true,
}) {
  return (
    <Box display="flex" gap={2} flexWrap="wrap">
      <TextField
        label="Search"
        name="search"
        value={filters.search}
        onChange={onChange}
      />

      {showAssigneeFilter && (
        <FormControl sx={{ minWidth: 180 }}>
          <InputLabel>Status</InputLabel>

          <Select
            name="status"
            label="Status"
            value={filters.status}
            onChange={onChange}
          >
            <MenuItem value="">All</MenuItem>
            <MenuItem value="TODO">TODO</MenuItem>
            <MenuItem value="IN_PROGRESS">IN PROGRESS</MenuItem>
            <MenuItem value="IN_REVIEW">IN REVIEW</MenuItem>
            <MenuItem value="DONE">DONE</MenuItem>
          </Select>
        </FormControl>
      )}

      <FormControl sx={{ minWidth: 180 }}>
        <InputLabel>Priority</InputLabel>

        <Select
          name="priority"
          label="Priority"
          value={filters.priority}
          onChange={onChange}
        >
          <MenuItem value="">All</MenuItem>
          <MenuItem value="LOW">LOW</MenuItem>
          <MenuItem value="MEDIUM">MEDIUM</MenuItem>
          <MenuItem value="HIGH">HIGH</MenuItem>
          <MenuItem value="CRITICAL">CRITICAL</MenuItem>
        </Select>
      </FormControl>

      <FormControl sx={{ minWidth: 220 }}>
        <InputLabel>Assigned To</InputLabel>

        <Select
          name="assignedToUserId"
          label="Assigned To"
          value={filters.assignedToUserId}
          onChange={onChange}
        >
          <MenuItem value="">All</MenuItem>

          {members.map((member) => (
            <MenuItem key={member.userId} value={member.userId}>
              {member.name}
            </MenuItem>
          ))}
        </Select>
      </FormControl>
    </Box>
  );
}

export default TaskFilters;
