
package ex4;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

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
        String email = request.getParameter("email");

        if (username == null || password == null || email == null ||
            username.trim().isEmpty() || password.trim().isEmpty() ||
            email.trim().isEmpty()) {

            response.getWriter().println(
                "<h2>Please fill all the fields!</h2>" +
                "<a href='signup.html'>Go Back</a>"
            );
            return;
        }

        User user = new User(
            username.trim(),
            password,
            email.trim()
        );

        boolean result = userDAO.register(user);

        if (result) {

            response.getWriter().println(
                "<h1>Registration Successful!</h1>" +
                "<h3>Welcome to Hospital Management System</h3>" +
                "<a href='login.html'>Login Here</a>"
            );

        } else {

            response.getWriter().println(
                "<h1>Registration Failed!</h1>" +
                "<p>Check the Eclipse Console for the database error.</p>" +
                "<a href='signup.html'>Try Again</a>"
            );
        }
    }
}
