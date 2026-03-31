package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/logout")                                     // Mapping this Servlet with "/logout" URL. When client(browser) sends request to "/logout" like like http://localhost:8080/ServletFilterDemo/logout, Then Servlet-Container identifies this mapping and executes this LogoutServlet.

public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession();                    // Calling getSession() method to obtain HttpSession object of this current user. Servlet Container creates a separate session object for each user to maintain user-specific data across multiple requests. We call .getSession() to ask the Container for the user's specific "Storage Box."(Session object). If the user is new, Tomcat creates a new HttpSession object and assigns a unique JSESSIONID to link this user to their data.

        session.invalidate();                             // Here we delete or destroy session object for the current user. After this line all data stored inside session object for the current user will be deleted or destroyed and current session is also destroyed. If user wants to start new session then they must have to log-in again for start new fresh session.
        // invalidate() method is used to completely destroy the current session object.
        // After calling this method:
        // 1. All data (attributes) stored inside session are removed.
        // 2. Session becomes invalid and cannot be used further.
        // 3. Container removes this session and its associated JSESSIONID mapping.
        // 4. Any further request from user will NOT have previous session data.
        // So logically this acts as "logout operation" because user authentication data stored in session is cleared.
        // If user tries to access protected resource again, they must log in again to create a new session.

        PrintWriter out = response.getWriter();                       // Get PrintWriter object to send character-based response to browser.
        response.setContentType("text/html");                        // Set content type so browser interprets response as HTML.

        out.println("<h1 style='color:red;' align=\"center\"> You are successfully logged out </h1>");               // Write main error message before include().
        out.println("<h2 style='color:red;' align=\"center\"> Please login again </h2>");
        RequestDispatcher rd = request.getRequestDispatcher("login.jsp");            // Get RequestDispatcher object for login.jsp inside same application.
        rd.include(request, response);                                           // include() executes login.jsp and appended its output to current response. Control returns back to this Filter class after execution. URL does not change. Only one request-response cycle happens.

    }
}
