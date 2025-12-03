<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.SalesReport"%>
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
    <meta name="viewport" content="width:device-width, initial-scale=1">
    <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
    <title>Sales Report</title>
</head>

<body>

<div class="app-shell">
    <div class="app-container">

        <h1 style="text-align:center; margin-top: 1.5rem;">Sales Report</h1>

        <div class="mt-4">

            <c:if test="${empty sales}">
                <h3 class="text-danger" style="text-align:center;">Sales Report not found!</h3>
            </c:if>

            <c:if test="${not empty sales}">
                <div class="card shadow-sm">
                    <div class="card-body">

                        <table class="table table-striped mb-0">
                          <thead class="thead-light">
                            <tr>
                              <th>Reservation Number</th>
                              <th>Reservation Date</th>
                              <th>Total Fare</th>
                              <th>Booking Fee</th>
                              <th>Representative SSN</th>
                              <th>First Name</th>
                              <th>Last Name</th>
                            </tr>
                          </thead>

                          <tbody>
                             <c:forEach items="${sales}" var="cd">
                               <tr>
                                 <td>${cd.getResrNo()}</td>
                                 <td>${cd.getResrDate()}</td>
                                 <td>${cd.getTotalFare()}</td>
                                 <td>${cd.getBookingFee()}</td>
                                 <td>${cd.getRepSSN()}</td>
                                 <td>${cd.getFirstName()}</td>
                                 <td>${cd.getLastName()}</td>
                               </tr>
                             </c:forEach>
                          </tbody>
                        </table>

                    </div>
                </div>
            </c:if>

        </div>

        <div class="container pt-3" style="text-align:center;">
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