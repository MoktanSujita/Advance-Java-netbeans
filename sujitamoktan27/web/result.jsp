<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Result</title>
</head>
<body>
    <%
        double p = Double.parseDouble(request.getParameter("p"));
        double t = Double.parseDouble(request.getParameter("t"));
        double r = Double.parseDouble(request.getParameter("r"));

        double si = (p * t * r) / 100;
    %>

    <h2>Simple Interest Result</h2>
    <p>Principal: <%= p %></p>
    <p>Time: <%= t %></p>
    <p>Rate: <%= r %></p>
    <p>Simple Interest: <%= si %></p>
</body>
</html>