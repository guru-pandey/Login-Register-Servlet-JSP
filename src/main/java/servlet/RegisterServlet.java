package servlet;

import dao.User;
import dao.UserDao;
import dao.UserDaoImplementation;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")                                       // We use annotations for Servlet configuration and mapping. When client(browser) sends "/register" url-pattern request, then RegisterServlet class will be identified by Servlet Container through this annotation and executed.
public class RegisterServlet extends HttpServlet {

    UserDao userDao = new UserDaoImplementation();                   // Create upcasted object of "UserDaoImplementation" class. Through this object we call methods of "UserDaoImplementation" class


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String userName = request.getParameter("username");                         // Here we call getParameter() on HttpServletRequest object to extract the value of "username" field sent by browser. The argument "username" must exactly match the name attribute of input tag in HTML form. Browser sends data in key-value format like username=guru, and this method retrieves only the value part.
        String email = request.getParameter("email");                               // Similarly, this line extracts the value of "email" parameter from the HTTP request body.
        String password = request.getParameter("password");                        // Similarly, this line extracts the value of "password" parameter from the HTTP request body.

        User user = new User();                             // Creating User object (POJO class) to hold user data in structured form.
        user.setUserName(userName);                        // Setting username into User object.
        user.setEmail(email);                              // Setting email User object.
        user.setPassword(password);                        // Setting password into User object.

        PrintWriter out = response.getWriter();            // Getting PrintWriter object to send HTML response to browser.

        if (userDao.isValidUser(userName, password)) {                 // Checking whether user already exists in database with given username and password. If true, it means user already registered (duplicate user case).

            response.setContentType("text/html");                                         // Set content type so browser interprets response as HTML.

            out.println("<h1 style='color:red;' align=\"center\"> User already exists, Please Login </h1>");         // Showing message to user that account already exists.
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");                                   // Get RequestDispatcher object for register.jsp inside same application.
            rd.include(request, response);                                                                           // include() executes login.jsp. Its output is appended to current response. Control returns back to this Servlet class after execution. URL does not change. Only one request-response cycle happens.
        }
        else {
            if (userDao.addUser(user)) {                                                    // If user does not exist, we try to insert new user into database using addUser() method. If insertion successful, method returns true.

                response.setContentType("text/html");                                         // Set content type so browser interprets response as HTML.

                out.println("<h1 style='color:red;' align=\"center\"> User successfully registered, Please Login </h1>");         // Write main error message before include().
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");                                   // Get RequestDispatcher object for login.jsp inside same application.
                rd.include(request, response);                                                                           // include() executes login.jsp. Its output is appended to current response. Control returns back to this Servlet class after execution. URL does not change. Only one request-response cycle happens.
            }
            else {                                                                            // Due to any reason, If user did not register, Then this else block will be executed.
                response.setContentType("text/html");                                         // Set content type so browser interprets response as HTML.

                out.println("<h1 style='color:red;' align=\"center\"> Something went wrong, Maybe this Username is not available, Please try again with another Username</h1>");         // Showing error message. Possible reason: user_name column has UNIQUE constraint in database. So if duplicate username is inserted, SQLException occurs in DAO layer and addUser() returns false.
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");                                   // Get RequestDispatcher object for register.jsp inside same application.
                rd.include(request, response);                                                                             // include() executes register.jsp. Its output is appended to current response. Control returns back to this Servlet class after execution. URL does not change. Only one request-response cycle happens.
            }
        }
    }
}
