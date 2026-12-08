<!-- src/main/webapp/views/addJob.jsp -->
<%@page language="java" %>
<html>
<head>
    <title>Add a job</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <form action="/add" method="post">
        <label for="jobId">Enter Job Id: </label>
        <input type="number" id="jobId" name="jobId"><br><br>

        <label for="jobProfile">Enter Job Profile: </label>
        <input type="text" id="jobProfile" name="jobProfile"><br><br>

        <label for="jobDescription">Enter Job Description: </label>
        <input type="text" id="jobDescription" name="jobDescription"><br><br>

        <label for="jobReqExperience">Enter Job ReqExperience: </label>
        <input type="number" id="jobReqExperience" name="jobReqExperience"><br><br>

        <label for="jobStack">Enter Job Stack: </label>
        <input type="text" id="jobStack" name="jobStack"><br><br>

        <button>Submit</button>
    </form>
</body>
</html>