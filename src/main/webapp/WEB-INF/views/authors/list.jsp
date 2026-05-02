<%@ include file="../header.jsp" %>
<h2>Authors</h2>

<c:if test="${not empty successMessage}">
    <div class="alert alert-success">${successMessage}</div>
</c:if>

<a class="btn" href="<c:url value='/authors/new'/>">+ Add Author</a>

<table>
    <thead>
    <tr>
        <th>ID</th><th>Name</th><th>Email</th><th>Country</th><th>Books</th><th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="a" items="${authors}">
        <tr>
            <td>${a.id}</td>
            <td><c:out value="${a.name}"/></td>
            <td><c:out value="${a.email}"/></td>
            <td><c:out value="${a.country}"/></td>
            <td>${a.books.size()}</td>
            <td class="actions">
                <a class="btn btn-secondary" href="<c:url value='/authors/${a.id}/edit'/>">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="../footer.jsp" %>
