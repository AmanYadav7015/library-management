<%@ include file="../header.jsp" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<h2><c:choose><c:when test="${book.id == null}">Add Book</c:when><c:otherwise>Edit Book</c:otherwise></c:choose></h2>

<c:if test="${not empty errorMessage}">
    <div class="alert alert-error">${errorMessage}</div>
</c:if>

<c:url var="actionUrl" value="${book.id == null ? '/books' : '/books/'.concat(book.id)}"/>

<form:form modelAttribute="book" action="${actionUrl}" method="post">
    <div class="form-group">
        <label>Title</label>
        <form:input path="title"/>
        <form:errors path="title" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>ISBN</label>
        <form:input path="isbn"/>
        <form:errors path="isbn" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>Price</label>
        <form:input path="price" type="number" step="0.01"/>
        <form:errors path="price" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>Publication Year</label>
        <form:input path="publicationYear" type="number"/>
        <form:errors path="publicationYear" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>Author</label>
        <select name="authorId" required>
            <option value="">-- Select author --</option>
            <c:forEach var="a" items="${authors}">
                <option value="${a.id}" <c:if test="${selectedAuthorId == a.id}">selected</c:if>>
                    <c:out value="${a.name}"/>
                </option>
            </c:forEach>
        </select>
    </div>
    <button type="submit" class="btn">Save</button>
    <a class="btn btn-secondary" href="<c:url value='/books'/>">Cancel</a>
</form:form>
<%@ include file="../footer.jsp" %>
