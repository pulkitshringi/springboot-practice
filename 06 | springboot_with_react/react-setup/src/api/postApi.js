// react-setup/src/api/postApi.js
// Every backend call lives here. They go to the Spring Boot backend (JobController)
// on port 8080. If the backend moves or renames an endpoint, change it only here.
import axios from "axios";

const BASE_URL = "http://localhost:8080";

// GET    /jobs            -> all jobs
export const getAllPosts = () => axios.get(`${BASE_URL}/jobs`);

// GET    /jobs/{id}       -> one job (used by the detail page and the edit form)
export const getPost = (id) => axios.get(`${BASE_URL}/jobs/${id}`);

// GET    /search/{text}   -> jobs whose profile or description contains the text
// encodeURIComponent makes text with spaces or symbols safe in a URL ("Spring Boot" -> "Spring%20Boot")
export const searchPosts = (text) =>
  axios.get(`${BASE_URL}/search/${encodeURIComponent(text)}`);

// POST   /jobs            -> create a job (body = the job)
export const addPost = (post) => axios.post(`${BASE_URL}/jobs`, post);

// PUT    /jobs/{id}       -> replace a job (body = the whole job)
export const updatePost = (id, post) => axios.put(`${BASE_URL}/jobs/${id}`, post);

// DELETE /jobs/{id}       -> delete a job
export const deletePost = (id) => axios.delete(`${BASE_URL}/jobs/${id}`);
