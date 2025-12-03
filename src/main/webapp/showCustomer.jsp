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
    This is the Customer Details page
    This page displays the data for each Customer object in the ArrayList from the getCustomers method in dao.CustomerDao class
    The details are fetched using the "customers" field from the request object
-->

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <meta name="viewport" content="width:device-width, initial-scale=1">
    <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
    <title>Customer Details</title>
</head>

<body>

<div class="app-shell">

    <div class="app-container">

        <h1 class="mb-4" style="text-align:center; margin-top: 1.5rem;">
            The Customer Details are:
        </h1>

        <c:if test="${empty customers}">
            <h3 class="text-danger" style="text-align:center;">Customer details not found!</h3>
        </c:if>

        <c:if test="${not empty customers}">
            <div class="card shadow-sm">
                <div class="card-body">

                    <table class="table table-striped mb-0">
                      <thead class="thead-light">
                        <tr>
                          <th>Customer Account No</th>
                          <th>First Name</th>
                          <th>Last Name</th>
                          <th>Address</th>
                          <th>City</th>
                          <th>State</th>
                          <th>Zip Code</th>
                          <th>Email</th>
                          <th>Credit Card</th>
                          <th>Rating</th>
                          <th></th>
                          <th></th>
                          <th></th>
                        </tr>
                      </thead>

                      <tbody>
                         <c:forEach items="${customers}" var="cd">
                           <tr>
                             <td>${cd.accountNo}</td>
                             <td>${cd.firstName}</td>
                             <td>${cd.lastName}</td>
                             <td>${cd.address}</td>
                             <td>${cd.city}</td>
                             <td>${cd.state}</td>
                             <td>${cd.zipCode}</td>
                             <td>${cd.email}</td>
                             <td>${cd.creditCard}</td>
                             <td>${cd.rating}</td>

                             <td>
                                <form method="POST" action="getCustomerFlightSuggestions">
                                    <input type="hidden" class="form-control" name="accountNo" value="${cd.accountNo}">
                                    <input type="submit" value="Suggestions" class="btn btn-primary btn-sm mt-1"/>
                                </form>
                             </td>

                             <td>
                                <form method="POST" action="editCustomer">
                                    <input type="hidden" class="form-control" name="accountNo" value="${cd.accountNo}">
                                    <input type="submit" value="Edit" class="btn btn-warning btn-sm mt-1"/>
                                </form>
                             </td>

                             <td>
                                <form method="POST" action="deleteCustomer">
                                    <input type="hidden" class="form-control" name="accountNo" value="${cd.accountNo}">
                                    <input type="submit" value="Delete" class="btn btn-danger btn-sm mt-1"/>
                                </form>
                             </td>
                           </tr>
                         </c:forEach>
                      </tbody>

                    </table>

                </div>
            </div>
        </c:if>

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