<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Auctions"%>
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
        <meta name="viewport" content="width:device-width, initial-scale=1">

        <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />

        <!-- Custom improved UI stylesheet -->
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>

        <div class="app-shell">

            <!-- Page heading -->
            <h1 class="page-title" style="text-align:center; margin-top: 1.5rem;">
                Reverse Auctions:
            </h1>

            <div class="app-container">
                <div class="container">

                    <h2 class="page-subtitle" style="margin-bottom: 1rem;">
                        View bids:
                    </h2>

                    <div class="row">
                        <div class="col mb-3">
                            <div class="card h-100">
                              <div class="card-body">
                                <h5 class="card-title">Bid Parameters</h5>
                                <div class="container px-0">
                                    <form method="POST" action="getReverseAuctions">
                                        <div class="form-group">
                                            <label for="airlineID">Airline ID</label>
                                            <input type="text" class="form-control" id="airlineID" name="airlineID" placeholder="Type Airline ID">
                                        </div>

                                        <div class="form-group">
                                            <label for="flightNo">Flight No</label>
                                            <input type="text" class="form-control" id="flightNo" name="flightNo" placeholder="Type Flight No">
                                        </div>

                                        <div class="form-group">
                                            <label for="seatClass">Class</label>
                                            <input type="text" class="form-control" id="seatClass" name="seatClass" placeholder="Type Class, example, First">
                                        </div>

                                        <div class="form-actions" style="margin-top: 0.75rem;">
                                            <input type="submit" name="typeofquery" value="Get Latest Bid" class="btn btn-primary"/>
                                            <input type="submit" name="typeofquery" value="Get All Bids" class="btn btn-primary"/>
                                        </div>
                                    </form>
                                </div>
                              </div>
                            </div>
                        </div>
                    </div>

                </div>
            </div>

            <div class="app-container" style="margin-top: 0.75rem;">
                <div class="container pt-1" style="text-align:center;">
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