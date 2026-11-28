<%-- © Copyright 2025-2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${appName} - Clients</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Client Management</h1>
            <p class="subtitle">${appName}</p>
        </header>

        <!-- Success Messages -->
        <c:if test="${not empty param.message}">
            <c:choose>
                <c:when test="${param.message == 'created'}">
                    <div class="alert alert-success">
                        Client created.
                    </div>
                </c:when>
                <c:when test="${param.message == 'updated'}">
                    <div class="alert alert-success">
                        Client updated.
                    </div>
                </c:when>
                <c:when test="${param.message == 'deleted'}">
                    <div class="alert alert-success">
                        Client deleted.
                    </div>
                </c:when>
            </c:choose>
        </c:if>

        <!-- TODO: Add search form (optional) -->
        <!-- <form method="get" action="${pageContext.request.contextPath}/clients" class="search-form">
            <input type="text" name="search" placeholder="Search by name..." />
            <button type="submit">Search</button>
        </form> -->

        <!-- Client Table -->
        <c:choose>
            <%-- Empty state: must be OUTSIDE the <table>, not inside <tbody> --%>
            <c:when test="${empty clients}">
                <div class="empty-state">
                    <p>No clients found.</p>
                </div>
            </c:when>

            <c:otherwise>
                <table class="table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Accounts</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="client" items="${clients}">
                            <tr>
                                <td>${client.id}</td>
                                <td><c:out value="${client.name}" /></td>
                                <td><c:out value="${client.email}" /></td>
                                <td>${empty client.accounts ? 0 : client.accounts.size()}</td>
                                <td>client-list
                                    <a href="${pageContext.request.contextPath}/client?action=view&id=${client.id}">View</a>
                                    <a href="${pageContext.request.contextPath}/client?action=edit&id=${client.id}">Edit</a>
                                    <c:if test="${deletionEnabled}">
                                        <form method="post"
                                              action="${pageContext.request.contextPath}/client"
                                              style="display:inline;"
                                              onsubmit="return confirm('Are you sure you want to delete this client?');">
                                            <input type="hidden" name="action" value="delete">
                                            <input type="hidden" name="id" value="${client.id}">
                                            <button type="submit">Delete</button>
                                        </form>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>

        <!-- Actions -->
        <div class="actions">
            <a href="${pageContext.request.contextPath}/client?action=new">New Client</a>
        </div>

        <footer>
            <p>
                Total Clients: ${clients.size()}
            </p>
        </footer>
    </div>
</body>
</html>