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
} from "@mui/material";

function UpdateMemberRoleDialog({ open, member, onClose, onSave }) {
  const [projectRole, setProjectRole] = useState("");

  useEffect(() => {
    if (member) {
      setProjectRole(member.projectRole);
    }
  }, [member]);

  const handleSubmit = () => {
    onSave({
      projectRole,
    });
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="xs">
      <DialogTitle>Update Member Role</DialogTitle>

      <DialogContent>
        <FormControl fullWidth margin="normal">
          <InputLabel>Role</InputLabel>

          <Select
            value={projectRole}
            label="Role"
            onChange={(e) => setProjectRole(e.target.value)}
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
          Update
        </Button>
      </DialogActions>
    </Dialog>
  );
}

export default UpdateMemberRoleDialog;
