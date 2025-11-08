<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>

<head>
    <title>Update Employee</title>
    <link href="webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>
<div class="container">
    <h2>Update Employee</h2>

    <c:if test="${not empty validationErrors}">
        <div class="alert alert-danger" role="alert">
            <h5>Please fix the following errors:</h5>
            <ul>
                <c:forEach items="${validationErrors}" var="error">
                    <li>${error}</li>
                </c:forEach>
            </ul>
        </div>
    </c:if>

    <form:form method="POST" modelAttribute="employee" action="update-employee">
        <form:input path="id" type="hidden"/>
        <input type="hidden" name="_method" value="PATCH"/>
        <div class="mb-3">
            <label for="name" class="form-label">Name *</label>
            <form:input path="name" cssClass="form-control" required="true"
                        placeholder="Enter employee name (2-100 characters)"/>
            <form:errors path="name" cssClass="text-danger"/>
            <div class="form-text">Name must be between 2 and 100 characters</div>
        </div>

        <div class="mb-3">
            <label for="email" class="form-label">Email *</label>
            <form:input path="email" type="email" cssClass="form-control" required="true"
                        placeholder="Enter valid email address"/>
            <form:errors path="email" cssClass="text-danger"/>
            <div class="form-text">Enter a valid email address (max 100 characters)</div>
        </div>

        <div class="mb-3">
            <label for="phoneNumber" class="form-label">Phone Number</label>
            <form:input path="phoneNumber" cssClass="form-control"
                        placeholder="Enter phone number (optional)"/>
            <form:errors path="phoneNumber" cssClass="text-danger"/>
            <div class="form-text">Phone number is optional (max 15 characters)</div>
        </div>

        <div class="mb-3">
            <label for="dob" class="form-label">Date of Birth *</label>
            <form:input path="dob" type="date" cssClass="form-control" required="true"/>
            <form:errors path="dob" cssClass="text-danger"/>
        </div>

        <button type="submit" class="btn btn-primary">Update Employee</button>
        <a href="list-employee" class="btn btn-secondary">Cancel</a>
    </form:form>

    <a href="list-employee" class="btn btn-secondary mt-3">Return to list</a>
</div>

<script src="webjars/jquery/3.6.0/jquery.min.js"></script>
<script src="webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
</body>

</html>