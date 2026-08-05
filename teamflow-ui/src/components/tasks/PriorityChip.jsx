import { Chip } from "@mui/material";

const priorityColor = {
  LOW: "success",
  MEDIUM: "info",
  HIGH: "warning",
  CRITICAL: "error",
};

function PriorityChip({ priority }) {
  return (
    <Chip
      label={priority}
      color={priorityColor[priority] || "default"}
      size="small"
    />
  );
}

export default PriorityChip;
