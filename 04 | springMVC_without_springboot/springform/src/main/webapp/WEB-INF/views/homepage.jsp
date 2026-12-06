<!-- src/main/webapp/WEB-INF/views/homepage.jsp -->
<%@page language="java" %>

<html>
<head>
    <title>"springboot calculator</title>
    <link rel="stylesheet" href="/style.css">
</head>
<body>
<h3>Welcome to springboot calculator</h3>
<form action="result">
    <label for="no1">Number 1: </label>
    <input type="number" name="no1" id="no1"><br>
    <label for="no2">Number 2: </label>
    <input type="number" name="no2" id="no2"><br>
    <button>Calculate Addition</button>
</form>
<h3>form for Alien -></h3>
<form action="alienResult">
    <label for="aId">Alien ID: </label>
    <input type="number" id="aId" name="aId"><br>
    <label for="aName">Alien Name: </label>
    <input type="text" id="aName" name="aName"><br>
    <button>Submit</button>
</form>
</body>
</html>



