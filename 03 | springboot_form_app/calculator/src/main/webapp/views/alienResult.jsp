<%@ page import="com.pulkit.calculator.Alien" %>
<%@page language="java" %>
<html>
<head>
    <title>Welcome alien</title>
</head>
<body>
    <h3>Welcome!</h3>
    <p>
        <%=request.getAttribute("specialAlien")%> <br/>
        ${requestScope.get("specialAlien")} <br/>
        ${specialAlien} <br/> <!-- recommended -->
    </p>
<h3>now printing individual stuff -></h3>
    <p>
        <%=((Alien) request.getAttribute("specialAlien")).getaName()%> <br/>
        ${requestScope.get("specialAlien").getaName()} <br/>
        ${specialAlien.getaName()} <br/> <!-- recommended -->
    </p>
</body>
</html>