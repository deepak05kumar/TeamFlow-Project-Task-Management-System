import { Dialog, DialogTitle, DialogContent, IconButton } from "@mui/material";
import CloseIcon from "@mui/icons-material/Close";
import TaskActivityTable from "./TaskActivityTable";

function TaskActivityDialog({ open, onClose, activities }) {
  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="lg">
      <DialogTitle>
        Task Activity
        <IconButton
          onClick={onClose}
          sx={{
            position: "absolute",
            right: 8,
            top: 8,
          }}
        >
          <CloseIcon />
        </IconButton>
      </DialogTitle>

      <DialogContent>
        <TaskActivityTable activities={activities} />
      </DialogContent>
    </Dialog>
  );
}

export default TaskActivityDialog;
