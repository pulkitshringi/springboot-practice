// react-setup/src/components/JobCard.jsx
// Shows one job. Used by the list page (Search.jsx) and the detail page (JobDetail.jsx).
import React from "react";
import { Link, useNavigate } from "react-router-dom";
import { Button, Card, CardActions, Typography } from "@mui/material";

const JobCard = ({ job, onDelete }) => {
  const navigate = useNavigate();

  return (
    <Card sx={{ padding: "3%", overflow: "hidden" }}>
      <Typography variant="body2" sx={{ color: "#585858" }}>
        ID: {job.jobId}
      </Typography>
      {/* The title links to /jobs/<id> */}
      <Typography
        variant="h5"
        component={Link}
        to={`/jobs/${job.jobId}`}
        sx={{ fontSize: "2rem", fontWeight: "600", color: "inherit", textDecoration: "none" }}
      >
        {job.jobProfile}
      </Typography>
      <Typography sx={{ color: "#585858", marginTop: "2%" }} variant="body1">
        Description: {job.jobDescription}
      </Typography>
      <Typography variant="h6" sx={{ mt: 2 }}>
        Years of Experience: {job.jobReqExperience} years
      </Typography>
      <Typography variant="body1">
        Skills: {(job.jobStack || []).join(" . ")}
      </Typography>

      <CardActions sx={{ px: 0, mt: 1 }}>
        <Button size="small" variant="outlined" onClick={() => navigate(`/edit/${job.jobId}`)}>
          Edit
        </Button>
        <Button size="small" variant="outlined" color="error" onClick={() => onDelete(job.jobId)}>
          Delete
        </Button>
      </CardActions>
    </Card>
  );
};

export default JobCard;
