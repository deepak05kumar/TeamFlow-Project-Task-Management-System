import { useEffect, useState } from "react";
import {
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  TextField,
} from "@mui/material";

function CommentDialog({ open, onClose, onSave, comment = null }) {
  const [formData, setFormData] = useState({
    comment: "",
  });

  useEffect(() => {
    if (comment) {
      setFormData({
        comment: comment.comment,
      });
    } else {
      setFormData({
        comment: "",
      });
    }
  }, [comment, open]);

  const handleChange = (e) => {
    setFormData({
      comment: e.target.value,
    });
  };

  const handleSubmit = () => {
    if (!formData.comment.trim()) return;

    onSave(formData);
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle>{comment ? "Edit Comment" : "Add Comment"}</DialogTitle>

      <DialogContent>
        <TextField
          margin="normal"
          fullWidth
          multiline
          rows={5}
          label="Comment"
          name="comment"
          value={formData.comment}
          onChange={handleChange}
          inputProps={{
            maxLength: 2000,
          }}
        />
      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>

        <Button variant="contained" onClick={handleSubmit}>
          {comment ? "Update" : "Add"}
        </Button>
      </DialogActions>
    </Dialog>
  );
}

export default CommentDialog;
