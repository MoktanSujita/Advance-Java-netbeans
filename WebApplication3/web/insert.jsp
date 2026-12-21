<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Insert Product</title>
</head>
<body>

<%
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/product_db",
            "root", "root"
        );

        String sql = "INSERT INTO product "
                   + "(id, name, price) "
                   + "VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, Integer.parseInt(request.getParameter("id")));
        ps.setString(2, request.getParameter("name"));
        ps.setDouble(3, Double.parseDouble(request.getParameter("price")));

        int result = ps.executeUpdate();

        if (result > 0) {
            out.println("<h2>Product Inserted Successfully!</h2>");
        }

        ps.close();
        con.close();

    } catch (Exception e) {
        out.println("<h2>Insertion Failed!</h2>");
        out.println(e);
    }
%>

    <a href="index.jsp">Back</a>

</body>
</html>