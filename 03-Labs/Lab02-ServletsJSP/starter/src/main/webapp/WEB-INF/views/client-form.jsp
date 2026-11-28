<%-- © Copyright 2025-2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${appName} - ${empty client ? 'New' : 'Edit'} Client</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>${empty client ? 'New' : 'Edit'} Client</h1>
        </header>

        <!-- TODO: Add error message display -->
        <!-- Hint: Check if param.error exists and display appropriate message -->
        <!-- Error Messages -->
        <c:if test="${not empty param.message}">
            <c:choose>
                <c:when test="${param.message == 'name_required'}">
                    <div class="alert alert-danger">
                       Name required.
                    </div>
                </c:when>
                <c:when test="${param.message == 'email_required'}">
                    <div class="alert alert-danger">
                        Email is required.
                    </div>
                </c:when>
                <c:otherwise>
                        <div class="alert alert-danger">
                                Error!
                        </div>
                </c:otherwise>
            </c:choose>
        </c:if>

        <!-- Client Form -->
        <form method="post" action="${pageContext.request.contextPath}/client" class="form">
            
            <!-- TODO: Add hidden field for action -->
            <!-- If client is empty: action="create" -->
            <!-- If client exists: action="update" -->
            <!-- Hint: Use c:choose or conditional expression -->

            <!-- Hidden Fields -->
            <input type="hidden" name="action" value="${empty client ? 'create' : 'update'}">
            <c:if test="${not empty client}">
                <input type="hidden" name="id" value="${client.id}">
            </c:if>

            <!-- Name Field -->
            <div class="form-group">
                 <label for="name">Name: <span style="color: red;">*</span></label>
                 <!-- input field for name -->
                 <input type="text"
                        id="name"
                        name="name"
                        value="<c:out value='${client.name}' />"
                        required
                        placeholder="Enter the client name">
             </div>
            </div>

            <!-- Email Field -->
            <div class="form-group">
                <label for="email">Email: <span class="required">*</span></label>
                <input type="email"
                       id="email"
                       name="email"
                       value="<c:out value='${client.email}' />"
                       required
                    <small>Valid email address</small>
            </div>

            <!-- Form Actions -->
            <div class="form-actions">
                <!-- submit button -->
                <!-- Text: "Create Client" if new, "Update Client" if editing -->
                    <button type="submit" class="btn btn-primary">
                        ${empty client ? '➕ Create Client' : ' Update Client'}
                    </button>
                     <!-- Cancel button -->
                    <a href="${pageContext.request.contextPath}/clients" class="btn btn-secondary">
                         Cancel
                    </a>
                </div>
                
            </div>
        </form>

        <!-- Help Text -->
        <div class="help-text">
            <p><span class="required">*</span> Required fields</p>
        </div>
    </div>
</body>
</html>