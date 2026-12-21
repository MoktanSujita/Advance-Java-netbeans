import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DataAccess")
public class DataAccess extends HttpServlet {

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root"
            );

            String sql = "INSERT INTO student "
                    + "(name, country, gender, dob) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("country"));
            ps.setString(3, request.getParameter("gender"));

            ps.setDate(4, java.sql.Date.valueOf(
                    request.getParameter("dob")));

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<h2>Data Inserted Successfully!</h2>");
            } else {
                out.println("<h2>Data Insertion Failed!</h2>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h2>Data Insertion Failed!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }
}