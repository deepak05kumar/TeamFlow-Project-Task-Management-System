import { useEffect, useState } from "react";
import {
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  Snackbar,
  Alert,
  Stack,
} from "@mui/material";

import {
  addComment,
  deleteComment,
  getComments,
  updateComment,
} from "../../api/commentApi";

import CommentDialog from "./CommentDialog";
import CommentList from "./CommentList";


function TaskCommentsDialog({ open, onClose, projectId, task }) {
  const [comments, setComments] = useState([]);
  const [commentDialogOpen, setCommentDialogOpen] = useState(false);
  const [selectedComment, setSelectedComment] = useState(null);

  const [snackbar, setSnackbar] = useState({
    open: false,
    severity: "success",
    message: "",
  });

  const loadComments = async () => {
    if (!task) return;

    try {
      const response = await getComments(projectId, task.id);

      setComments(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  useEffect(() => {
    if (open) {
      loadComments();
    }
  }, [open, task]);

  const handleSave = async (data) => {
    try {
      if (selectedComment) {
        await updateComment(projectId, task.id, selectedComment.id, data);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Comment updated successfully.",
        });
      } else {
        await addComment(projectId, task.id, data);

        setSnackbar({
          open: true,
          severity: "success",
          message: "Comment added successfully.",
        });
      }

      setCommentDialogOpen(false);
      setSelectedComment(null);

      loadComments();
    } catch (error) {
      console.error(error);

      setSnackbar({
        open: true,
        severity: "error",
        message: "Failed to save comment.",
      });
    }
  };

  const handleDelete = async (comment) => {
    if (!window.confirm("Delete this comment?")) return;

    try {
      await deleteComment(projectId, task.id, comment.id);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Comment deleted successfully.",
      });

      loadComments();
    } catch (error) {
      console.error(error);

      setSnackbar({
        open: true,
        severity: "error",
        message: "Failed to delete comment.",
      });
    }
  };

  return (
    <>
      <Dialog open={open} onClose={onClose} fullWidth maxWidth="md">
        <DialogTitle>Task Comments</DialogTitle>

        <DialogContent>
          <Stack direction="row" justifyContent="flex-end" mb={2}>
            <Button
              variant="contained"
              onClick={() => {
                setSelectedComment(null);
                setCommentDialogOpen(true);
              }}
            >
              Add Comment
            </Button>
          </Stack>

          <CommentList
            comments={comments}
            onEdit={(comment) => {
              setSelectedComment(comment);
              setCommentDialogOpen(true);
            }}
            onDelete={handleDelete}
          />
        </DialogContent>

        <DialogActions>
          <Button onClick={onClose}>Close</Button>
        </DialogActions>
      </Dialog>

      <CommentDialog
        open={commentDialogOpen}
        onClose={() => {
          setCommentDialogOpen(false);
          setSelectedComment(null);
        }}
        onSave={handleSave}
        comment={selectedComment}
      />

      <Snackbar
        open={snackbar.open}
        autoHideDuration={3000}
        onClose={() =>
          setSnackbar((prev) => ({
            ...prev,
            open: false,
          }))
        }
      >
        <Alert severity={snackbar.severity} variant="filled">
          {snackbar.message}
        </Alert>
      </Snackbar>
    </>
  );
}

export default TaskCommentsDialog;
