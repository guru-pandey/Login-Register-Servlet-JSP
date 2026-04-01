package servlet;

import dao.UserDao;
import dao.UserDaoImplementation;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")                                          // We use annotations for Servlet configuration and mapping. When client(browser) sends "/LoginServlet" url-pattern request, then LoginServlet class will be identified by Servlet Container through this annotation and executed.
public class LoginServlet extends HttpServlet {

    UserDao userDao = new UserDaoImplementation();                   // Create upcasted object of "UserDaoImplementation" class. Through this object we call methods of "UserDaoImplementation" class

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String userName = request.getParameter("username");                     // Here we call getParameter() on HttpServletRequest object to extract the value of "username" field sent by browser. The argument "username" must exactly match the name attribute of input tag in HTML form. Browser sends data in key-value format like username=guru, and this method retrieves only the value part.
        String password = request.getParameter("password");                    // Similarly, this line extracts the value of "password" parameter from the HTTP request body.

        PrintWriter out = response.getWriter();                                    // Get PrintWriter object to send character-based response to browser.
        if(userDao.isValidUser(userName, password)) {                              // Through upcasted instance object userDao, we call userDaoImplementation class's isValidUser() method. isValidUser() compare user credentials from database and check username & password are correct or not.

            HttpSession session = request.getSession();                            // Calling getSession() method to obtain HttpSession object of this current user. Servlet Container creates a separate session object for each user to maintain user-specific data across multiple requests. We call .getSession() to ask the Container for the user's specific "Storage Box."(Session object). If the user is new, Tomcat creates a new HttpSession object and assigns a unique JSESSIONID to link this user to their data.
            session.setAttribute("username", userName);                      // Here we store the username as a key-value pair inside the Session Object for specific user. Unlike 'request.setAttribute', data stored in the Session is not destroyed after this request; it stays alive so we can retrieve it in any other Servlet or JSP during the user's entire visit. (Remember that every user have their separate session object & for each user we store this data inside their specific session object).

            response.sendRedirect("welcome.jsp");                         // sendRedirect() tells browser to send a new request to homePage.jsp. Here server sends 302 status code and Location header to browser. Now the servlet send response to browser with redirection instruction. That servlet response tells browser (servlet -> servlet container -> Web server -> browser) to send new request to "/homePage". And browser receives this, changes its URL to "homePage.jsp", and sends BRAND-NEW request to the server.
                                                                                  // Note: Because it is a new request, the original 'HttpServletRequest' object is destroyed, but our data is safe because we stored it in the 'HttpSession' object which survives the redirect.
        }
        else {
            response.setContentType("text/html");                                         // Set content type so browser interprets response as HTML.

            out.println("<h1 style='color:red;' align=\"center\"> Wrong credentials, Please try again </h1>");         // Write main error message before include().
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");                                   // Get RequestDispatcher object for login.jsp inside same application.
            rd.include(request, response);                                                                          // include() executes login.jsp. Its output is appended to current response. Control returns back to this Servlet class after execution. URL does not change. Only one request-response cycle happens.

        }
    }
}
