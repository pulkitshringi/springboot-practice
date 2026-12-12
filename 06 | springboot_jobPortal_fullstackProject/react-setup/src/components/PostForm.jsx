// react-setup/src/components/PostForm.jsx
// One form for both pages:
//   /create    -> empty form, saves with POST /jobs
//   /edit/:id  -> form filled with the job, saves with PUT /jobs/{id}
// Field names match the Spring Boot model Job (jobId, jobProfile, ...).
import React, { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Box, Button, Paper, TextField, Typography, Alert } from "@mui/material";
import { addPost, getPost, updatePost } from "../api/postApi";

const emptyForm = {
  jobId: "",
  jobProfile: "",
  jobDescription: "",
  jobReqExperience: 0,
  jobStack: "", // typed as "Java, Js, Ts" and turned into an array on save
};

const PostForm = () => {
  const { id } = useParams();      // id from the URL; undefined on /create
  const isEdit = Boolean(id);
  const navigate = useNavigate();  // to go back to the list after saving

  const [form, setForm] = useState(emptyForm);
  const [error, setError] = useState("");

  // Edit mode: load the job and put its values in the form
  useEffect(() => {
    if (!isEdit) {
      setForm(emptyForm); // reset when going from an edit page to /create
      return;
    }
    getPost(id)
      .then((res) => {
        // For an unknown id the backend answers 200 with an empty job (jobId 0)
        if (!res.data || !res.data.jobId) {
          setError("No job found with id " + id);
          return;
        }
        setForm({ ...res.data, jobStack: (res.data.jobStack || []).join(", ") });
      })
      .catch((err) => setError("Could not load the job: " + err.message));
  }, [id, isEdit]);

  // One change handler for every field: uses the input's "name"
  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault(); // stop the browser from reloading the page
    // Build the JSON body exactly like the Job class in Spring Boot
    const job = {
      jobId: Number(form.jobId),
      jobProfile: form.jobProfile,
      jobDescription: form.jobDescription,
      jobReqExperience: Number(form.jobReqExperience),
      jobStack: form.jobStack
        .split(",")
        .map((s) => s.trim())
        .filter((s) => s !== ""),
    };
    try {
      if (isEdit) {
        await updatePost(id, job); // backend reads jobId from the body
      } else {
        await addPost(job);
      }
      navigate("/jobs"); // back to the list
    } catch (err) {
      setError("Could not save the job: " + err.message);
    }
  };

  return (
    <Paper sx={{ maxWidth: 600, margin: "3% auto", padding: "3%" }}>
      <Typography variant="h5" gutterBottom>
        {isEdit ? "Edit Post" : "Add Post"}
      </Typography>

      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

      <Box component="form" onSubmit={handleSubmit}>
        {/* The backend does not generate ids, so we send one. It can't change in edit mode. */}
        <TextField
          label="Job ID"
          name="jobId"
          type="number"
          inputProps={{ min: 1 }}
          value={form.jobId}
          onChange={handleChange}
          disabled={isEdit}
          required
          fullWidth
          margin="normal"
        />
        <TextField
          label="Profile"
          name="jobProfile"
          value={form.jobProfile}
          onChange={handleChange}
          required
          fullWidth
          margin="normal"
        />
        <TextField
          label="Description"
          name="jobDescription"
          value={form.jobDescription}
          onChange={handleChange}
          required
          fullWidth
          multiline
          rows={3}
          margin="normal"
        />
        <TextField
          label="Years of Experience"
          name="jobReqExperience"
          type="number"
          inputProps={{ min: 0 }}
          value={form.jobReqExperience}
          onChange={handleChange}
          required
          fullWidth
          margin="normal"
        />
        <TextField
          label="Tech Stack (comma separated)"
          name="jobStack"
          placeholder="Java, Spring Boot, React"
          value={form.jobStack}
          onChange={handleChange}
          required
          fullWidth
          margin="normal"
        />
        <Box sx={{ display: "flex", gap: 2, mt: 2 }}>
          <Button type="submit" variant="contained">
            {isEdit ? "Update" : "Add"}
          </Button>
          <Button variant="outlined" onClick={() => navigate("/jobs")}>
            Cancel
          </Button>
        </Box>
      </Box>
    </Paper>
  );
};

export default PostForm;
