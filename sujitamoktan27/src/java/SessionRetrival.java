import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/session")
public class SessionRetrival extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession();

        // Store value in session
        session.setAttribute("college", "swastik College");

        // Retrieve value from session
        String name = (String) session.getAttribute("college");

        out.println("<h2>College Name: " + name + "</h2>");
    }
}