<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Flight"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page isELIgnored="false" %> 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">


<!--
    This is the Item Details page
    This page displays the data for each item
    The details are fetched using the "items" field from the request object
-->

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
    <title>Flight Details</title>
</head>

<body>

<div class="app-shell">
    <div class="app-container">

        <h1 class="mt-4 text-center">Flight Details</h1>

        <div class="container mt-4">

            <c:if test="${empty flights}">
                <h3>Flights not found!</h3>
            </c:if>

            <c:if test="${not empty flights}">
                <div class="table-responsive">
                    <table class="table table-striped table-bordered shadow-sm">
                      <thead class="thead-light">
                        <tr>
                          <th>Airline ID</th>
                          <th>Flight Number</th>
                          <th>Number of Seats</th>
                          <th>Days Operating</th>
                          <th>Min Length of Stay</th>
                          <th>Max Length of Stay</th>
                        </tr>
                      </thead>
                      <tbody>
                         <c:forEach items="${flights}" var="cd">
                           <tr>
                             <td>${cd.getAirlineID()}</td>
                             <td>${cd.getFlightNo()}</td>
                             <td>${cd.getNumOfSeats()}</td>
                             <td>${cd.getDaysOperating()}</td>
                             <td>${cd.getMinLengthOfStay()}</td>
                             <td>${cd.getMaxLengthOfStay()}</td>
                           </tr>
                         </c:forEach>
                      </tbody>
                    </table>
                </div>
            </c:if>

        </div>

        <div class="container pt-3 text-center">
            <form action="home.jsp">
                <input type="submit" value="Home" class="btn btn-primary"/>
            </form>
        </div>

    </div>
</div>

<script src="webjars/jquery/3.3.1-1/jquery.min.js"></script>
<script src="webjars/bootstrap/4.1.3/js/bootstrap.min.js"></script>

</body>
</html>