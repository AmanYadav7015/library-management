<%@ include file="../header.jsp" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<h2><c:choose><c:when test="${author.id == null}">Add Author</c:when><c:otherwise>Edit Author</c:otherwise></c:choose></h2>

<c:if test="${not empty errorMessage}">
    <div class="alert alert-error">${errorMessage}</div>
</c:if>

<c:url var="actionUrl" value="${author.id == null ? '/authors' : '/authors/'.concat(author.id)}"/>

<form:form modelAttribute="author" action="${actionUrl}" method="post">
    <div class="form-group">
        <label>Name</label>
        <form:input path="name"/>
        <form:errors path="name" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>Email</label>
        <form:input path="email"/>
        <form:errors path="email" cssClass="field-error" element="div"/>
    </div>
    <div class="form-group">
        <label>Country</label>
        <form:input path="country"/>
        <form:errors path="country" cssClass="field-error" element="div"/>
    </div>
    <button type="submit" class="btn">Save</button>
    <a class="btn btn-secondary" href="<c:url value='/authors'/>">Cancel</a>
</form:form>
<%@ include file="../footer.jsp" %>
