import { Box, Typography } from "@mui/material";
import CommentCard from "./CommentCard";

function CommentList({ comments = [], onEdit, onDelete }) {
  if (comments.length === 0) {
    return (
      <Box py={3} textAlign="center">
        <Typography color="text.secondary">No comments yet.</Typography>
      </Box>
    );
  }

  return (
    <Box>
      {comments.map((comment) => (
        <CommentCard
          key={comment.id}
          comment={comment}
          onEdit={onEdit}
          onDelete={onDelete}
        />
      ))}
    </Box>
  );
}

export default CommentList;
