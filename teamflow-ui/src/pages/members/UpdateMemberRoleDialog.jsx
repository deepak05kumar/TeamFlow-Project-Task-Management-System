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

const ROLES = ["OWNER", "MANAGER", "MEMBER"];

function UpdateMemberRoleDialog({
  open,
  member,
  onClose,
  onSave,
}) {
  const [projectRole, setProjectRole] = useState("");

  useEffect(() => {
    if (open && member) {
      setProjectRole(member.projectRole);
    }
  }, [open, member]);

  const handleSubmit = () => {
    onSave({
      projectRole,
    });
  };

  return (
    <Dialog
      open={open}
      onClose={onClose}
      fullWidth
      maxWidth="xs"
    >
      <DialogTitle>Update Member Role</DialogTitle>

      <DialogContent>
        <FormControl
          fullWidth
          margin="normal"
        >
          <InputLabel>Role</InputLabel>

          <Select
            label="Role"
            value={projectRole}
            onChange={(e) => setProjectRole(e.target.value)}
          >
            {ROLES.map((role) => (
              <MenuItem
                key={role}
                value={role}
              >
                {role}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>
          Cancel
        </Button>

        <Button
          variant="contained"
          onClick={handleSubmit}
          disabled={!projectRole}
        >
          Update
        </Button>
      </DialogActions>
    </Dialog>
  );
}

export default UpdateMemberRoleDialog;