// react-setup/src/components/JobDetail.jsx
// Detail page ("/jobs/:id"): shows the one job whose id is in the URL
import React, { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { Alert, Box, Button, Typography } from "@mui/material";
import { deletePost, getPost } from "../api/postApi";
import JobCard from "./JobCard";

const JobDetail = () => {
  const { id } = useParams(); // "1" for /jobs/1
  const navigate = useNavigate();
  const [job, setJob] = useState(null); // null = not loaded yet
  const [error, setError] = useState("");

  useEffect(() => {
    setJob(null);
    setError("");
    getPost(id)
      .then((res) => {
        // For an unknown id the backend answers 200 with an empty job (jobId 0)
        if (res.data && res.data.jobId) setJob(res.data);
        else setError("No job found with id " + id);
      })
      .catch((err) => setError("Could not load the job: " + err.message));
  }, [id]);

  const handleDelete = async (jobId) => {
    if (!window.confirm("Delete this post?")) return;
    try {
      await deletePost(jobId);
      navigate("/jobs"); // the job is gone, so go back to the list
    } catch (err) {
      setError("Could not delete the post: " + err.message);
    }
  };

  return (
    <Box sx={{ maxWidth: 600, margin: "3% auto" }}>
      <Button component={Link} to="/jobs" sx={{ mb: 2 }}>
        ← All jobs
      </Button>

      {error && <Alert severity="error">{error}</Alert>}
      {!job && !error && <Typography>Loading...</Typography>}
      {job && <JobCard job={job} onDelete={handleDelete} />}
    </Box>
  );
};

export default JobDetail;
