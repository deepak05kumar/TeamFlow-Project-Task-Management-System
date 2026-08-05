import {
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  TextField,
} from "@mui/material";

function TaskDialog({
  open,
  onClose,
  onSave,
  form,
  onChange,
  members,
  editing,
}) {
  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle>{editing ? "Edit Task" : "Create Task"}</DialogTitle>

      <DialogContent>
        <TextField
          margin="normal"
          fullWidth
          label="Title"
          name="title"
          value={form.title}
          onChange={onChange}
        />

        <TextField
          margin="normal"
          fullWidth
          multiline
          rows={4}
          label="Description"
          name="description"
          value={form.description}
          onChange={onChange}
        />

        <FormControl fullWidth margin="normal">
          <InputLabel>Priority</InputLabel>

          <Select
            name="priority"
            value={form.priority}
            label="Priority"
            onChange={onChange}
          >
            <MenuItem value="LOW">LOW</MenuItem>
            <MenuItem value="MEDIUM">MEDIUM</MenuItem>
            <MenuItem value="HIGH">HIGH</MenuItem>
            <MenuItem value="CRITICAL">CRITICAL</MenuItem>
          </Select>
        </FormControl>

        <TextField
          margin="normal"
          fullWidth
          type="date"
          name="dueDate"
          label="Due Date"
          value={form.dueDate}
          onChange={onChange}
          InputLabelProps={{
            shrink: true,
          }}
        />

        <FormControl fullWidth margin="normal">
          <InputLabel>Assign To</InputLabel>

          <Select
            name="assignedToUserId"
            value={form.assignedToUserId}
            label="Assign To"
            onChange={onChange}
          >
            <MenuItem value="">Unassigned</MenuItem>

            {members.map((member) => (
              <MenuItem key={member.userId} value={member.userId}>
                {member.name}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>

        <Button variant="contained" onClick={onSave}>
          Save
        </Button>
      </DialogActions>
    </Dialog>
  );
}

export default TaskDialog;

{
  /* <TextField
  margin="normal"
  fullWidth
  type="date"
  name="dueDate"
  label="Due Date"
  value={form.dueDate}
  onChange={onChange}
  InputLabelProps={{
    shrink: true,
  }}
/> */
}
