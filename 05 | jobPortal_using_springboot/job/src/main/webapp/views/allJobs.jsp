<!-- src/main/webapp/views/allJobs.jsp -->
<%@ page import="com.pulkit.job.model.Job" %>
<%@ page import="java.util.List" %>
<%@ page language="java" %>

<html>
<head>
    <title>All Jobs</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h3>All Jobs -></h3>

<%
    List<Job> jobList =
            (List<Job>) request.getAttribute("jobList");

    if (jobList == null || jobList.isEmpty()) {
%>

<p>No jobs found.</p>

<%
} else {
    for (Job job : jobList) {
%>

<div class="job-card">
    <p>Job ID: <%= job.getJobId() %></p>
    <p>Job Profile: <%= job.getJobProfile() %></p>
    <p>Job Description: <%= job.getJobDescription() %></p>
    <p>Job Required Experience: <%= job.getJobReqExperience() %></p>
    <p>Job Tech Stack: <%= job.getJobStack() %></p>
</div>

<%
        }
    }
%>

</body>
</html>
