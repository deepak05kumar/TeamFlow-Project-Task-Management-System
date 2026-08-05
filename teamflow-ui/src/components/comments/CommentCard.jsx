import {
  Box,
  Card,
  CardContent,
  IconButton,
  Stack,
  Tooltip,
  Typography,
} from "@mui/material";

import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";

function CommentCard({ comment, onEdit, onDelete }) {
  return (
    <Card sx={{ mb: 2 }}>
      <CardContent>
        <Stack
          direction="row"
          justifyContent="space-between"
          alignItems="flex-start"
        >
          <Box flex={1}>
            <Typography variant="subtitle2" fontWeight="bold">
              {comment.userName}
            </Typography>

            <Typography variant="caption" color="text.secondary">
              {new Date(comment.createdAt).toLocaleString()}
            </Typography>

            <Typography
              mt={2}
              sx={{
                whiteSpace: "pre-wrap",
                wordBreak: "break-word",
              }}
            >
              {comment.comment}
            </Typography>
          </Box>

          <Stack direction="row" spacing={1}>
            {onEdit && (
              <Tooltip title="Edit">
                <IconButton color="primary" onClick={() => onEdit(comment)}>
                  <EditIcon />
                </IconButton>
              </Tooltip>
            )}

            {onDelete && (
              <Tooltip title="Delete">
                <IconButton color="error" onClick={() => onDelete(comment)}>
                  <DeleteIcon />
                </IconButton>
              </Tooltip>
            )}
          </Stack>
        </Stack>
      </CardContent>
    </Card>
  );
}

export default CommentCard;
