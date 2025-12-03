<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Customer"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page isELIgnored="false" %> 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<!--
    This is the Search Movies page
    This page displays fields to search an movie by type or by name
    The movie type details are fetched from "movies" request attribute
-->

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
        <title>Search Flights Revenue Summary</title>
    </head>
    <body>

    <div class="app-shell">
        <div class="app-container">

            <h1 class="text-center" style="margin-top: 2rem;">Search Flights</h1>

            <div class="container mt-4">
                <h2 class="mb-3">Search Options:</h2>

                <div class="row">
                    <!-- Search by Flight Number -->
                    <div class="col-md-4 mb-3">
                        <div class="card shadow-sm h-100">
                          <div class="card-body">
                            <h5 class="card-title">Search by Flight Number</h5>
                            <div class="container px-0">
                                <form method="POST" action="searchRevenueSummary">
                                    <div class="form-group">
                                        <label for="flightNum">Flight Number:</label>
                                        <input type="text"
                                               class="form-control"
                                               id="flightNum"
                                               name="flightNum"
                                               placeholder="Type Flight Number or a Part of it">
                                    </div>

                                    <div class="form-group mt-3">
                                        <label for="airlineID">Airline ID:</label>
                                        <input type="text"
                                               class="form-control"
                                               id="airlineID"
                                               name="airlineID"
                                               placeholder="Type Airline ID">
                                    </div>

                                    <div class="text-center mt-3">
                                        <input type="submit" value="Search" class="btn btn-primary"/>
                                    </div>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <!-- Search by Destination City -->
                    <div class="col-md-4 mb-3">
                        <div class="card shadow-sm h-100">
                          <div class="card-body">
                            <h5 class="card-title">Search by Destination City</h5>
                            <div class="container px-0">
                                <form method="POST" action="searchRevenueSummary">
                                    <div class="form-group">
                                        <label for="destCity">Destination City:</label>
                                        <input type="text"
                                               class="form-control"
                                               id="destCity"
                                               name="destCity"
                                               placeholder="Type Destination City or a Part of it">
                                    </div>

                                    <div class="text-center mt-3">
                                        <input type="submit" value="Search" class="btn btn-primary"/>
                                    </div>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                    <!-- Search by Customer -->
                    <div class="col-md-4 mb-3">
                        <div class="card shadow-sm h-100">
                          <div class="card-body">
                            <h5 class="card-title">Search by Customer</h5>
                            <div class="container px-0">
                                <form method="POST" action="searchRevenueSummary">
                                    <div class="form-group">
                                        <label for="customerName">Customer Name:</label>
                                        <input type="text"
                                               class="form-control"
                                               id="customerName"
                                               name="customerName"
                                               placeholder="Type Customer Name or a Part of it">
                                    </div>

                                    <div class="text-center mt-3">
                                        <input type="submit" value="Search" class="btn btn-primary"/>
                                    </div>
                                </form>
                            </div>
                          </div>
                        </div>
                    </div>

                </div>
            </div>

            <div class="container pt-3 text-center">
                <form action="home.jsp">
                    <input type="submit" value="Home" class="btn btn-primary"/>
                </form>
            </div>

        </div>
    </div>

    <script src="webjars/jquery/3.3.1/jquery.min.js"></script>
    <script src="webjars/bootstrap/4.1.3/bootstrap.min.js"></script>
    </body>
</html>