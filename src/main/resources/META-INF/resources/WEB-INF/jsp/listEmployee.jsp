<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<html>
<head>
    <title>Employees</title>
    <link href="webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h1>Employee List:</h1>
    <!-- Search + Add -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <a href="add-employee" class="btn btn-success">Add New Employee</a>
        <form class="d-flex" action="list-employee" method="get">
            <input type="text" name="name" class="form-control me-2" placeholder="Search by name"
                   value="${fn:escapeXml(name)}"/>
            <input type="hidden" name="size" value="${employees.size}"/>
            <button type="submit" class="btn btn-outline-primary">Search</button>
        </form>
    </div>

    <table class="table table-striped">
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Date of Birth</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${empty employees || employees.totalElements == 0}">
                <tr>
                    <td colspan="6" class="text-center text-muted">
                        No employees found. Database is empty.
                    </td>
                </tr>
            </c:when>
            <c:otherwise>
                <c:forEach items="${employees.content}" var="emp">
                    <tr>
                        <td>${emp.id}</td>
                        <td>${emp.name}</td>
                        <td>${emp.email}</td>
                        <td>${emp.phoneNumber}</td>
                        <td>${emp.dob}</td>
                        <td>
                            <a href="<c:url value='/update-employee?id=${emp.id}'/>"
                               class="btn btn-sm btn-primary">Edit</a>
                            <form action="<c:url value='/delete-employee'/>" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="${emp.id}"/>
                                <button type="submit" class="btn btn-sm btn-danger"
                                        onclick="return confirm('Are you sure you want to delete this employee?');">
                                    Delete
                                </button>
                            </form>

                        </td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>

    <!-- Pagination summary -->
    <c:if test="${employees.totalElements > 0}">
        <div class="d-flex justify-content-between align-items-center">
            <div class="text-muted">
                Showing
                <strong>${employees.number * employees.size + 1}</strong>
                -
                <strong>${employees.number * employees.size + employees.numberOfElements}</strong>
                of
                <strong>${employees.totalElements}</strong>
                results
            </div>

            <!-- Pagination controls -->
            <nav aria-label="Employee pagination">
                <ul class="pagination mb-0">
                    <li class="page-item ${employees.first ? 'disabled' : ''}">
                        <a class="page-link"
                           href="list-employee?page=${employees.number - 1}&size=${employees.size}&name=${fn:escapeXml(name)}"
                           tabindex="-1" aria-disabled="${employees.first}">Previous</a>
                    </li>

                    <c:forEach var="i" begin="0" end="${employees.totalPages - 1}">
                        <li class="page-item ${i == employees.number ? 'active' : ''}">
                            <a class="page-link"
                               href="list-employee?page=${i}&size=${employees.size}&name=${fn:escapeXml(name)}">
                                    ${i + 1}
                            </a>
                        </li>
                    </c:forEach>

                    <li class="page-item ${employees.last ? 'disabled' : ''}">
                        <a class="page-link"
                           href="list-employee?page=${employees.number + 1}&size=${employees.size}&name=${fn:escapeXml(name)}"
                           aria-disabled="${employees.last}">Next</a>
                    </li>
                </ul>
            </nav>
        </div>
    </c:if>
</div>

<script src="webjars/jquery/3.6.0/jquery.min.js"></script>