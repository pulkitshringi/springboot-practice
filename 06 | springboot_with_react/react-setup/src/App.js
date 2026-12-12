// react-setup/src/App.js
import './App.css';
import { BrowserRouter, Routes, Route, Link, Navigate } from "react-router-dom";
import { AppBar, Toolbar, Typography, Button } from "@mui/material";
import Search from './components/Search';
import PostForm from './components/PostForm';
import JobDetail from './components/JobDetail';
import NotFound from './components/NotFound';

function App() {
  return (
    // BrowserRouter connects React to the browser URL
    <BrowserRouter>
      {/* Top bar: shown on every page */}
      <AppBar position="static">
        <Toolbar>
          <Typography
            variant="h6"
            component={Link}
            to="/jobs"
            sx={{ flexGrow: 1, color: "inherit", textDecoration: "none" }}
          >
            Job Portal
          </Typography>
          <Button color="inherit" component={Link} to="/create">
            Add Post
          </Button>
        </Toolbar>
      </AppBar>

      {/* Routes: which component to show for which URL */}
      <Routes>
        {/* "/" has no page of its own: it sends you to /jobs */}
        <Route path="/" element={<Navigate to="/jobs" replace />} />
        <Route path="/jobs" element={<Search />} />
        <Route path="/jobs/:id" element={<JobDetail />} />
        <Route path="/search/:query" element={<Search />} />
        {/* "/search" with no text has nothing to search for: show all jobs */}
        <Route path="/search" element={<Navigate to="/jobs" replace />} />
        <Route path="/create" element={<PostForm />} />
        <Route path="/edit/:id" element={<PostForm />} />
        {/* "*" matches any URL not listed above */}
        <Route path="*" element={<NotFound />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
