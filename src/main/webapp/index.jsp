<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<!--
    This is the login page
    This page contains a text field for username and another for password
    This page redirects to the Home page
-->

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />

        <!-- Custom improved UI stylesheet -->
        <link rel="stylesheet" href="css/style.css">

        <title>Login | Online Travel Reservation System</title>
    </head>

    <body>

        <!-- Page Title -->
        <h1 class="page-title" style="text-align:center; margin-top: 2rem;">
            Welcome to Online Travel Reservation System
        </h1>

        <div class="app-container" style="max-width: 420px;">

            <h2 class="page-subtitle" style="text-align:center;">Login</h2>

            <%
                String email = (String)session.getAttribute("email");
                String role = (String)session.getAttribute("role");

                // redirect to home page if already logged in
                if(email != null) {
                    if(role.equals("manager")) {
                        response.sendRedirect("managerHome.jsp");
                    }
                    else if(role.equals("customerRepresentative")) {
                        response.sendRedirect("customerRepresentativeHome.jsp");
                    }
                    else {
                        response.sendRedirect("home.jsp");
                    }
                }

                String status = request.getParameter("status");
                if(status != null) {
                    if(status.equals("false")) {
            %>
                        <div class="alert alert-error">Incorrect Login credentials!</div>
            <%
                    }
                    else {
            %>
                        <div class="alert alert-error">Some error occurred! Please try again.</div>
            <%
                    }
                }
            %>

            <!-- Card wrapper added around form -->
            <div class="card" style="margin-top: 1rem;">

                <form action="login">

                    <div class="form-group">
                        <input type="email"
                               class="form-control"
                               name="username"
                               placeholder="Username"
                               required>
                    </div>

                    <div class="form-group">
                        <input type="password"
                               class="form-control"
                               name="password"
                               placeholder="Password"
                               required>
                    </div>

                    <input type="submit"
                           value="Login"
                           class="btn btn-primary"
                           style="width:100%; margin-top: 0.5rem;">
                </form>

            </div>

        </div>

        <script src="webjars/jquery/3.3.1/jquery.min.js"></script>
        <script src="webjars/bootstrap/4.1.3/bootstrap.min.js"></script>

    </body>
</html>