
<%@ page import="com.pulkit.job.Job" %>
<%@ page import="java.util.List" %>
<%@ page language="java" %>

<html>
<head>
    <title>All Jobs</title>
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

<p>Job ID: <%= job.getJobId() %></p>
<p>Job Profile: <%= job.getJobProfile() %></p>
<p>Job Description: <%= job.getJobDescription() %></p>
<p>Job Required Experience: <%= job.getJobReqExperience() %></p>
<p>Job Tech Stack: <%= job.getJobStack() %></p>
<hr>

<%
        }
    }
%>

</body>
</html>
