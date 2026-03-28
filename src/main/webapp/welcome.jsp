<%@ page import="jakarta.servlet.http.HttpSession" %>

<body>
    <%
        if (session != null && session.getAttribute("username") != null) {                // Check if the session is not null and the username attribute is set. Here we try to check user is logged-in or not. If user logged-in, Then access this page otherwise log to logout page
        }
        else {
            response.sendRedirect("login.jsp");                                    // Redirect to the login page if the session is not valid
        }
    %>

    <div class="container">
        <h1>Welcome, <%= session.getAttribute("username") %>!</h1>              <!-- // Get the username from the session -->
        <p>We're delighted to have you on our platform.</p>
        you can <a href="logout.jsp">LOGOUT</a> securely.
    </div>

</body>

<!-- All the below code inside head tag is for page title and styling & designing the welcome page (welcome.jsp) -->
<head>
    <title>Welcome Page</title>

    <style>

        body {
            font-family: 'Arial', sans-serif;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            height: 100vh;
            margin: 0;
            background-color: #AEFD6C;
            background-size: cover;
            background-position: center center;
            background-repeat: no-repeat;
            color: #333;
        }

        .container {
            width: 600px;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 1, 0.5);
            background-color: white;
            text-align: center;
        }

        h1 {
            font-weight: bold;
            color: #007BFF;
        }

        p {
            margin: 20px 0;
            line-height: 1.6;
        }

        .emoji {
            font-size: 24px;
            margin-right: 5px;
        }


        .links a {
            margin: 0 10px;
            text-decoration: none;
            color: #007BFF;
            font-weight: bold;
            transition: color 0.3s ease;
        }

        .links a:hover {
            color: #0056b3;
            font-size: 20px;
            text-transform: uppercase;
        }
    </style>

</head>

</html>