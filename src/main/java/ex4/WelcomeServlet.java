
package ex4;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    private String escapeHTML(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        if ("logout".equals(request.getParameter("action"))) {

            session.invalidate();
            response.sendRedirect("login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        List<User> users = userDAO.getAllUsers();

        response.getWriter().println(
            "<!DOCTYPE html>" +
            "<html><head><title>Hospital Dashboard</title>" +
            "<style>" +
            "body{font-family:Arial;background:#eef5fa;padding:30px;}" +
            "h1{color:#087e8b;}" +
            "table{border-collapse:collapse;width:100%;background:white;}" +
            "th,td{border:1px solid #ccc;padding:12px;text-align:left;}" +
            "th{background:#087e8b;color:white;}" +
            "a{color:#087e8b;text-decoration:none;}" +
            "</style></head><body>"
        );

        response.getWriter().println(
            "<h1>Hospital Management Dashboard</h1>" +
            "<h3>Welcome, " + escapeHTML(username) + "!</h3>" +
            "<h2>Registered Hospital Users</h2>"
        );

        response.getWriter().println(
            "<table><tr>" +
            "<th>ID</th>" +
            "<th>Username</th>" +
            "<th>Email</th>" +
            "<th>Created At</th>" +
            "</tr>"
        );

        for (User user : users) {

            response.getWriter().println(
                "<tr>" +
                "<td>" + user.getId() + "</td>" +
                "<td>" + escapeHTML(user.getUsername()) + "</td>" +
                "<td>" + escapeHTML(user.getEmail()) + "</td>" +
                "<td>" + escapeHTML(user.getCreatedAt()) + "</td>" +
                "</tr>"
            );
        }

        response.getWriter().println(
            "</table><br>" +
            "<a href='WelcomeServlet?action=logout'>Logout</a>" +
            "</body></html>"
        );
    }
}
