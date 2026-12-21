<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Simple Interest</title>
</head>
<body>
    <h2>Simple Interest Calculator</h2>

    <form action="result.jsp" method="post">
        Principal:
        <input type="text" name="p" required><br><br>

        Time:
        <input type="text" name="t" required><br><br>

        Rate:
        <input type="text" name="r" required><br><br>

        <input type="submit" value="Calculate">
    </form>
</body>
</html>