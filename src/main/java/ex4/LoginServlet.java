
package ex4;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || password == null ||
            username.trim().isEmpty() || password.isEmpty()) {

            response.getWriter().println(
                "<h2>Please enter username and password!</h2>" +
                "<a href='login.html'>Go Back</a>"
            );
            return;
        }

        User user = userDAO.login(username.trim(), password);

        if (user != null) {

            HttpSession session = request.getSession();
            session.setAttribute("username", user.getUsername());

            response.sendRedirect("WelcomeServlet");

        } else {

            response.getWriter().println(
                "<h2>Invalid Username or Password!</h2>" +
                "<a href='login.html'>Try Again</a>"
            );
        }
    }
}
