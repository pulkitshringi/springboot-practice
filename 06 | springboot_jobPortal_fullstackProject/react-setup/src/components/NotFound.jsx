// react-setup/src/components/NotFound.jsx
// Shown for any URL that no other route matches (route path="*" in App.js)
import React from "react";
import { Link, useLocation } from "react-router-dom";
import { Box, Button, Typography } from "@mui/material";

const NotFound = () => {
  const location = useLocation(); // the URL the user typed

  return (
    <Box sx={{ textAlign: "center", mt: 8 }}>
      <Typography variant="h2" sx={{ fontWeight: 600 }}>404</Typography>
      <Typography variant="h5" gutterBottom>Page not found</Typography>
      <Typography sx={{ color: "#585858", mb: 3 }}>
        There is no page at <code>{location.pathname}</code>
      </Typography>
      <Button variant="contained" component={Link} to="/jobs">
        Go to all jobs
      </Button>
    </Box>
  );
};

export default NotFound;
