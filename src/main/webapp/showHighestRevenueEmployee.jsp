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
    This is the Highest Revenue Employee Details page
    This page displays the data for Employee (Customer Representative) who generated the highest revenue
    The details are fetched using the "employee" field from the request object
-->

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
    <title>Highest Revenue Employee Details</title>
</head>

<body>

<div class="app-shell">
    <div class="app-container">

        <h1 class="text-center" style="margin-top: 2rem;">Highest Revenue Customer Representative</h1>

        <div class="container mt-4">

            <h3>The Customer Representative that generated the highest revenue is:</h3>

            <c:if test="${empty employee}">
                <h3>Customer Representative details not found!</h3>
            </c:if>

            <c:if test="${not empty employee}">
                <div class="card shadow-sm mt-3">
                    <div class="card-body">

                        <table class="table table-striped mb-0">
                            <thead>
                                <tr>
                                    <th>SSN</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>${employee.getSSN()}</td>
                                </tr>
                            </tbody>
                        </table>

                    </div>
                </div>
            </c:if>

        </div>

        <div class="container text-center pt-4">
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