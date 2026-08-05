import {
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  Stack,
  TextField,
} from "@mui/material";

function ProjectDialog({ open, onClose, onSave, form, onChange, project }) {
  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle>{project ? "Edit Project" : "Create Project"}</DialogTitle>

      <DialogContent>
        <Stack spacing={3} sx={{ mt: 2 }}>
          <TextField
            label="Project Name"
            name="name"
            value={form.name}
            onChange={onChange}
            required
            fullWidth
          />

          <TextField
            label="Description"
            name="description"
            value={form.description}
            onChange={onChange}
            multiline
            rows={4}
            fullWidth
          />
        </Stack>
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

export default ProjectDialog;
