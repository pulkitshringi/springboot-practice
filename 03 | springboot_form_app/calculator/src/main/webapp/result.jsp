<!-- src/main/webapp/result.jsp -->
<%@page language="java" %>
<html>
<head>
    <title>Result</title>
</head>
    <body>
        <h3>Output is -> </h3>
        <%=session.getAttribute("result")%>
        <!-- OR -->
    ${sessionScope.get("result")}
        <!-- OR -->
    ${result}
    </body>
</html>