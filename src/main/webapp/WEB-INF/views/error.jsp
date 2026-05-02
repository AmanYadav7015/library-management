<%@ include file="header.jsp" %>
<h2>Something went wrong</h2>
<div class="alert alert-error">${errorMessage}</div>
<a class="btn" href="<c:url value='/'/>">Back to Home</a>
<%@ include file="footer.jsp" %>
