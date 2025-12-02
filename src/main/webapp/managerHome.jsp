<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<!--
    This is the Home page for Manager
    This page contains various buttons to navigate the online auction house
    This page contains manager specific accessible buttons
-->

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
        <meta name="viewport" content="width:device-width, initial-scale=1">
        <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
        <link rel="stylesheet" href="css/style.css">

        <title>Manager Home</title>
    </head>
    <body>

    <div class="app-shell">

        <br>
        <br>
        <br>

        <!-- Main heading -->
        <h1 class="page-title" style="text-align:center; margin-bottom: 0.5rem;">
            Welcome to the Online Travel Reservation System!
        </h1>

        <br>

        <div class="app-container">
            <div class="container">

                <h2 class="page-subtitle" style="margin-bottom: 1rem;">
                    Manager Options:
                </h2>

                <%
                    String email = (String)session.getAttribute("email");
                    String role = (String)session.getAttribute("role");

                    //redirect to appropriate home page if already logged in
                    if(email != null) {
                        if(role.equals("customerRepresentative")) {
                            response.sendRedirect("customerRepresentativeHome.jsp");
                        }
                        else if(!role.equals("manager")){
                            response.sendRedirect("home.jsp");
                        }
                    }
                    else {
                        // redirect to log in if not alreaddy logged in
                        response.sendRedirect("index.jsp");
                    }

                %>

                <div class="row">

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">Manage Employee</h5>
                            <div class="container px-0">
                                <form action="addEmployee.jsp">
                                    <input type="submit" value="Add Employee" class="btn btn-primary"/>
                                </form>
                                <form action="getEmployees" class="pt-1">
                                    <input type="submit" value="View / Edit / Delete Employee" class="btn btn-primary"/>
                                </form>

                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">Sales Report</h5>
                            <div class="container px-0">
                                <form action="searchSalesReport.jsp">
                                    <input type="submit" value="Sales Report" class="btn btn-success"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">Flights</h5>
                            <div class="container px-0">
                                <form action="getFlights">
                                    <input type="submit" value="View Flights" class="btn btn-primary"/>
                                </form>
                                <form action="searchFlightsByAirport"  class="pt-1">
                                    <input type="submit" value="Search Flights" class="btn btn-primary"/>
                                </form>
                                <form action="getOnTimeFlights"  class="pt-1">
                                    <input type="submit" value="On-time Flights" class="btn btn-primary"/>
                                </form>
                                <form action="getDelayedFlights"  class="pt-1">
                                    <input type="submit" value="Delayed Flights" class="btn btn-primary"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <br>
                    <br>
                    <br>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">Search Reservations</h5>
                            <div class="container px-0">
                                <form action="searchFlightReservations">
                                    <input type="submit" value="Search Reservations" class="btn btn-primary"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">List of Customers by flight</h5>
                            <div class="container px-0">
                                <form action="listCustomersByFlight">
                                    <input type="submit" value="List Customers" class="btn btn-primary"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">Revenue Summary</h5>
                            <div class="container px-0">
                                <form action="searchRevenueSummary">
                                    <input type="submit" value="Revenue Summary" class="btn btn-primary"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">View Highest Revenue Generators</h5>
                            <div class="container px-0">
                                <form action="getHighestRevenue">
                                    <input type="submit" value="Customer Representative" class="btn btn-success"/>
                                </form>
                                <form action="getHighestRevenueCustomer" class="pt-1">
                                    <input type="submit" value="Customer" class="btn btn	success"/>
                                </form>

                            </div>
                          </div>
                        </div>
                    </div>

                    <div class="col mb-3">
                        <div class="card h-100">
                          <div class="card-body">
                            <h5 class="card-title">View Most Active Flights</h5>
                            <div class="container px-0">
                                <form action="getMostActiveFlights">
                                    <input type="submit" value="View Most Active Flights" class="btn btn-primary"/>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                </div>


            </div>
        </div>

        <div class="app-container" style="margin-top: 0.75rem;">
            <div class="container">
                <form action="logout">
                    <input type="submit" value="Logout" class="btn btn-danger"/>
                </form>
            </div>
        </div>

    </div>

        <script src="webjars/jquery/3.3.1/jquery.min.js"></script>
        <script src="webjars/bootstrap/4.1.3/bootstrap.min.js"></script>
    </body>
</html>