<!-- src/main/webapp/views/alienResult.jsp -->
<%@ page import="com.pulkit.calculator.Alien" %>
<%@page language="java" %>
<html>
<head>
    <title>Welcome alien</title>
</head>
<body>
    <h3>Welcome!</h3>
    <p>
        <%=request.getAttribute("alien")%> <br/>
        ${requestScope.get("alien")} <br/>
        ${alien} <br/> <!-- recommended -->
    </p>
<h3>now printing individual stuff -></h3>
    <p>
        <%=((Alien) request.getAttribute("alien")).getaName()%> <br/>
        ${requestScope.get("alien").getaName()} <br/>
        ${alien.getaName()} <br/> <!-- recommended -->
    </p>
</body>
</html>