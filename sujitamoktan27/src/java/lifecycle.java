import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/life")
public class lifecycle extends HttpServlet {

    public void init() throws ServletException {
        System.out.println("Servlet Initialized");
    }

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<h1>Servlet Life Cycle</h1>");
        out.println("Servlet is Processing");
    }

    public void destroy() {
        System.out.println("Servlet Destroyed");
    }
}