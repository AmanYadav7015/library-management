<%@ include file="../header.jsp" %>
<h2>Books (joined with Authors)</h2>
<p style="color:#7f8c8d;">Data below is fetched via a custom JPQL <code>INNER JOIN</code> query between Books and Authors.</p>

<c:if test="${not empty successMessage}">
    <div class="alert alert-success">${successMessage}</div>
</c:if>

<a class="btn" href="<c:url value='/books/new'/>">+ Add Book</a>

<table>
    <thead>
    <tr>
        <th>ID</th><th>Title</th><th>ISBN</th><th>Price</th><th>Year</th>
        <th>Author</th><th>Country</th><th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="b" items="${books}">
        <tr>
            <td>${b.bookId}</td>
            <td><c:out value="${b.title}"/></td>
            <td>${b.isbn}</td>
            <td>${b.price}</td>
            <td>${b.publicationYear}</td>
            <td><c:out value="${b.authorName}"/></td>
            <td><c:out value="${b.authorCountry}"/></td>
            <td class="actions">
                <a class="btn btn-secondary" href="<c:url value='/books/${b.bookId}/edit'/>">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="../footer.jsp" %>
