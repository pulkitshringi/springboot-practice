// react-setup/src/components/Search.jsx
// List page: search box + one JobCard per job
//   /jobs           -> all jobs
//   /search/:query  -> only the jobs that match, for example /search/Java
import React, { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { Alert, Box, Button, Grid, TextField, Typography } from "@mui/material";
import { deletePost, getAllPosts, searchPosts } from "../api/postApi";
import JobCard from "./JobCard";

const Search = () => {
  const [post, setPost] = useState(null);     // list of posts (null = not loaded yet)
  const [query, setQuery] = useState("");     // text in the search box (what you type)
  const [error, setError] = useState("");

  const { query: urlQuery } = useParams();    // "Java" for /search/Java; undefined on /jobs
  const q = urlQuery || "";
  const navigate = useNavigate();
  const location = useLocation();             // location.key changes on every navigation

  // Runs when the page opens and every time the URL changes
  // (a new search, Clear, or a click on the logo)
  useEffect(() => {
    setQuery(q); // show the URL's search text in the box
    const loadPosts = async () => {
      try {
        const response = q ? await searchPosts(q) : await getAllPosts();
        setPost(response.data);
        setError("");
      } catch (err) {
        setError("Could not load posts. Is the backend running? (" + err.message + ")");
        setPost([]);
      }
    };
    loadPosts();
  }, [q, location.key]);

  // Search and Clear only change the URL; the useEffect above does the loading
  const handleSearch = (e) => {
    e.preventDefault(); // stop the form from reloading the page
    const text = query.trim();
    // encodeURIComponent makes spaces and symbols safe in the URL ("Spring Boot" -> "Spring%20Boot")
    navigate(text ? `/search/${encodeURIComponent(text)}` : "/jobs");
  };

  const handleClear = () => {
    navigate("/jobs");
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this post?")) return;
    try {
      await deletePost(id);
      setPost(post.filter((p) => p.jobId !== id)); // remove it from the screen
    } catch (err) {
      setError("Could not delete the post: " + err.message);
    }
  };

  return (
    <Box sx={{ padding: "2%" }}>
      {/* Search box */}
      <Box component="form" onSubmit={handleSearch} sx={{ display: "flex", gap: 2, mb: 3 }}>
        <TextField
          label="Search posts"
          placeholder="e.g. Java"
          value={query}
          onChange={(e) => setQuery(e.target.value)}
          size="small"
          fullWidth
        />
        <Button type="submit" variant="contained">Search</Button>
        <Button variant="outlined" onClick={handleClear}>Clear</Button>
      </Box>

      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

      {post && post.length === 0 && !error && (
        <Typography>No posts found.</Typography>
      )}

      <Grid container spacing={2}>
        {post &&
          post.map((p) => (
            <Grid key={p.jobId} item xs={12} md={6} lg={4}>
              <JobCard job={p} onDelete={handleDelete} />
            </Grid>
          ))}
      </Grid>
    </Box>
  );
};

export default Search;
