<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Product Form</title>
</head>
<body>

    <h2>Product Details</h2>

    <form action="insert.jsp" method="post">
        <table border="0" cellpadding="10">

            <tr>
                <td>Product ID:</td>
                <td><input type="number" name="id" required></td>
            </tr>

            <tr>
                <td>Product Name:</td>
                <td><input type="text" name="name" required></td>
            </tr>

            <tr>
                <td>Price:</td>
                <td><input type="number" step="0.01"
                           name="price" required></td>
            </tr>

            

        </table>

        <br>
        <input type="submit" value="Submit">
    </form>

</body>
</html>