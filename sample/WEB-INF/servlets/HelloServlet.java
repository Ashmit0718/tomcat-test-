import java.io.*;
import javax.servlet.*;

public class HelloServlet extends GenericServlet {
    public void service(ServletRequest req, ServletResponse resp)
            throws ServletException, IOException {
        
        // Get the name parameter from the request
        String name = req.getParameter("name");
        
        // Set response content type
        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        
        // Generate HTML response
        pw.println("<html>");
        pw.println("<head><title>Greeting</title></head>");
        pw.println("<body>");
        pw.println("<h2>Hello, " + name + "!</h2>");
        pw.println("<p>Welcome to the world of Servlets!</p>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}