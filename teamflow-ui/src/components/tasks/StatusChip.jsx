import { Chip } from "@mui/material";

const statusColor = {
  TODO: "default",
  IN_PROGRESS: "primary",
  IN_REVIEW: "warning",
  DONE: "success",
};

function StatusChip({ status }) {
  return (
    <Chip
      label={status.replace("_", " ")}
      color={statusColor[status] || "default"}
      size="small"
    />
  );
}

export default StatusChip;
