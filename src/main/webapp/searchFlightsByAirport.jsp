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
        <title>Search Flights</title>
    </head>
    <body>

    <div class="app-shell">
        <div class="app-container">

            <h1 style="margin-top: 2rem; text-align:center;">Search Flights</h1>

            <div class="container mt-4">
                <h2 class="mb-3">Search Options:</h2>

                <div class="row">
                    <div class="col-md-8 offset-md-2">
                        <div class="card shadow-sm">
                          <div class="card-body">
                            <h5 class="card-title">Search by Airport Name</h5>
                            <div class="container px-0">
                                <form method="POST" action="searchFlightsByAirport">
                                    <div class="form-group">
                                        <label for="airportName">Airport Name</label>
                                        <input type="text"
                                               class="form-control"
                                               id="airportName"
                                               name="airportName"
                                               placeholder="Type Airport Name">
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