<%@ include file="header.jsp" %>
<h2>Welcome</h2>
<p>This is a Spring Boot application demonstrating CRUD operations for <strong>Books</strong> and <strong>Authors</strong>.</p>
<ul>
    <li><a href="<c:url value='/authors'/>">Manage Authors</a></li>
    <li><a href="<c:url value='/books'/>">Manage Books (with author join)</a></li>
</ul>
<%@ include file="footer.jsp" %>
