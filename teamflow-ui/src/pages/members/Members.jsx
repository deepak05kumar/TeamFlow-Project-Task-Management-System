import { useState, useEffect } from "react";
import { useParams } from "react-router-dom";

import {
  Alert,
  Box,
  Button,
  CircularProgress,
  Paper,
  Snackbar,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Typography,
} from "@mui/material";

import MuiAlert from "@mui/material/Alert";
import AddIcon from "@mui/icons-material/Add";

import AddMemberDialog from "../../components/members/AddMemberDialog";

import EditIcon from "@mui/icons-material/Edit";
import IconButton from "@mui/material/IconButton";

import UpdateMemberRoleDialog from "../../components/members/UpdateMemberRoleDialog";
// import UpdateMemberRoleDialog from "./UpdateMemberRoleDialog";

import {
  getProjectMembers,
  addProjectMember,
  updateProjectMemberRole,
  removeProjectMember,
} from "../../api/projectMemberApi";

import DeleteIcon from "@mui/icons-material/Delete";
import DeleteMemberDialog from "../../components/members/DeleteMemberDialog";

function Members() {
  const { projectId } = useParams();

  const [deleteDialogOpen, setDeleteDialogOpen] = useState(false);

  const [editDialogOpen, setEditDialogOpen] = useState(false);
  const [selectedMember, setSelectedMember] = useState(null);

  const [members, setMembers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [dialogOpen, setDialogOpen] = useState(false);

  const [snackbar, setSnackbar] = useState({
    open: false,
    severity: "success",
    message: "",
  });

  const handleDeleteMember = (member) => {
    setSelectedMember(member);
    setDeleteDialogOpen(true);
  };

  const handleEditMember = (member) => {
    setSelectedMember(member);
    setEditDialogOpen(true);
  };

  const handleUpdateRole = async (data) => {
    try {
      await updateProjectMemberRole(projectId, selectedMember.id, data);

      setEditDialogOpen(false);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Member role updated successfully.",
      });

      loadMembers();
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Failed to update member role.",
      });
    }
  };

  const loadMembers = async () => {
    try {
      setLoading(true);

      const response = await getProjectMembers(projectId);

      setMembers(response.data);
    } catch (err) {
      setError(err.response?.data?.message || "Failed to load members.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadMembers();
  }, [projectId]);

  const handleAddMember = async (data) => {
    try {
      await addProjectMember(projectId, data);

      setDialogOpen(false);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Member added successfully.",
      });

      loadMembers();
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Failed to add member.",
      });
    }
  };

  const handleConfirmDelete = async () => {
    try {
      await removeProjectMember(projectId, selectedMember.id);

      setDeleteDialogOpen(false);

      setSnackbar({
        open: true,
        severity: "success",
        message: "Member removed successfully.",
      });

      loadMembers();
    } catch (err) {
      setSnackbar({
        open: true,
        severity: "error",
        message: err.response?.data?.message || "Failed to remove member.",
      });
    }
  };

  if (loading) {
    return <CircularProgress />;
  }

  if (error) {
    return <Alert severity="error">{error}</Alert>;
  }

  return (
    <>
      <Box
        display="flex"
        justifyContent="space-between"
        alignItems="center"
        mb={3}
      >
        <Typography variant="h4" fontWeight="bold">
          Project Members
        </Typography>

        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={() => setDialogOpen(true)}
        >
          Add Member
        </Button>
      </Box>

      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Name</TableCell>
              <TableCell>Email</TableCell>
              <TableCell>Role</TableCell>
              <TableCell>Joined At</TableCell>
              <TableCell align="center">Actions</TableCell>
            </TableRow>
          </TableHead>

          <TableBody>
            {members.length === 0 ? (
              <TableRow>
                <TableCell colSpan={5} align="center">
                  No members found.
                </TableCell>
              </TableRow>
            ) : (
              members.map((member) => (
                <TableRow key={member.id}>
                  <TableCell>{member.name}</TableCell>
                  <TableCell>{member.email}</TableCell>
                  <TableCell>{member.projectRole}</TableCell>
                  <TableCell>
                    {new Date(member.joinedAt).toLocaleString()}
                  </TableCell>

                  <TableCell align="center">
                    <IconButton
                      color="primary"
                      onClick={() => handleEditMember(member)}
                    >
                      <EditIcon />
                    </IconButton>

                    <IconButton
                      color="error"
                      onClick={() => handleDeleteMember(member)}
                    >
                      <DeleteIcon />
                    </IconButton>
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </TableContainer>

      <AddMemberDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSave={handleAddMember}
      />

      <UpdateMemberRoleDialog
        open={editDialogOpen}
        member={selectedMember}
        onClose={() => setEditDialogOpen(false)}
        onSave={handleUpdateRole}
      />

      <DeleteMemberDialog
        open={deleteDialogOpen}
        member={selectedMember}
        onClose={() => setDeleteDialogOpen(false)}
        onConfirm={handleConfirmDelete}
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
        <MuiAlert severity={snackbar.severity} variant="filled">
          {snackbar.message}
        </MuiAlert>
      </Snackbar>
    </>
  );
}

export default Members;
