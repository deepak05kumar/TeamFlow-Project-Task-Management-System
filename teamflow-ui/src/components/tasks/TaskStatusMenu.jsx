import { useState } from "react";
import { Chip, Menu, MenuItem } from "@mui/material";

const STATUSES = ["TODO", "IN_PROGRESS", "IN_REVIEW", "DONE"];

function TaskStatusMenu({ status, onChange }) {
  const [anchorEl, setAnchorEl] = useState(null);

  const open = Boolean(anchorEl);

  const handleSelect = (newStatus) => {
    setAnchorEl(null);

    if (newStatus !== status) {
      onChange(newStatus);
    }
  };

  return (
    <>
      <Chip
        clickable
        label={status.replaceAll("_", " ")}
        onClick={(e) => setAnchorEl(e.currentTarget)}
      />

      <Menu anchorEl={anchorEl} open={open} onClose={() => setAnchorEl(null)}>
        {STATUSES.map((item) => (
          <MenuItem key={item} onClick={() => handleSelect(item)}>
            {item.replaceAll("_", " ")}
          </MenuItem>
        ))}
      </Menu>
    </>
  );
}

export default TaskStatusMenu;
