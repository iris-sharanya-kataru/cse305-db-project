<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Flight"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page isELIgnored="false" %> 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">


<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="webjars/bootstrap/4.1.3/css/bootstrap.min.css" rel="stylesheet" />
    <title>Flight Suggestions</title>
</head>

<body class="container pt-4">

    <h1 class="mb-4">Flight Suggestions:</h1>

    <div class="container">

        <c:if test="${empty items}">
            <h3 class="text-danger">Items not found!</h3>
        </c:if>

        <c:if test="${not empty items}">
            <div class="card shadow-sm">
                <div class="card-body">

                    <table class="table table-striped mb-0">
                        <thead class="thead-light">
                            <tr>
                                <th>Airline ID</th>
                                <th>Flight Number</th>
                                <th>Total Reservations</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:forEach items="${items}" var="cd">
                                <tr>
                                    <td>${cd.getAirlineID()}</td>
                                    <td>${cd.getFlightNo()}</td>
                                    <td>${cd.getNumReservations()}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                </div>
            </div>
        </c:if>

    </div>

    <div class="container pt-3">
        <form action="home.jsp">
            <input type="submit" value="Home" class="btn btn-primary"/>
        </form>
    </div>

    <script src="webjars/jquery/3.3.1-1/jquery.min.js"></script>
    <script src="webjars/bootstrap/4.1.3/js/bootstrap.min.js"></script>

</body>
</html>