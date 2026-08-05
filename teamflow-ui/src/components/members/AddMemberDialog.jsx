import { useEffect, useState } from "react";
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

const EMPTY_FORM = {
  email: "",
  projectRole: "MEMBER",
};

function AddMemberDialog({ open, onClose, onSave }) {
  const [form, setForm] = useState(EMPTY_FORM);

  useEffect(() => {
    if (open) {
      setForm(EMPTY_FORM);
    }
  }, [open]);

  const handleChange = (e) => {
    const { name, value } = e.target;

    setForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = () => {
    onSave(form);
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle>Add Project Member</DialogTitle>

      <DialogContent>
        <TextField
          margin="normal"
          fullWidth
          label="User Email"
          name="email"
          value={form.email}
          onChange={handleChange}
        />

        <FormControl fullWidth margin="normal">
          <InputLabel>Role</InputLabel>

          <Select
            label="Role"
            name="projectRole"
            value={form.projectRole}
            onChange={handleChange}
          >
            <MenuItem value="OWNER">OWNER</MenuItem>

            <MenuItem value="MANAGER">MANAGER</MenuItem>

            <MenuItem value="MEMBER">MEMBER</MenuItem>
          </Select>
        </FormControl>
      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>

        <Button variant="contained" onClick={handleSubmit}>
          Add Member
        </Button>
      </DialogActions>
    </Dialog>
  );
}

export default AddMemberDialog;
