<!-- src/main/webapp/WEB-INF/views/result.jsp -->
<%@page language="java" %>
<html>
<head>
    <title>Result</title>
</head>
<body>
<h3>Output is -> </h3>
<%=request.getAttribute("result")%>
${requestScope.get("result")}
${result}
</body>
</html>