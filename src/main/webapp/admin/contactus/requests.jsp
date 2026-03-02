<%@ page isELIgnored="false"%>
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Contact Requests</title>
<style>
body {
	margin: 20px;
}

h1 {
	color: black;
	text-align: center;
}

h2 {
	color: black;
	margin-top: 30px;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 10px;
}

th, td {
	border: 1px solid gray;
	padding: 8px;
	text-align: left;
}

th {
	background-color: darkgray;
	color: white;
}

a {
	color: blue;
	text-decoration: none;
}
</style>
</head>
<body>
	<h1>Contact Requests Dashboard</h1>
<%
	response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
	if (session.getAttribute("admin") == null) {
    	response.sendRedirect(request.getContextPath() + "/admin/login.jsp");
    	return;
	}
%>

	<h2>Active Requests (${fn:length(activeRequests)})</h2>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Message</th>
			<th>TimeStamp</th>
			<th>UpdatedAt</th>
			<th>Action</th>
		</tr>
		<c:choose>
			<c:when test="${not empty activeRequests}">
				<c:forEach var="req" items="${activeRequests}">
					<tr>
						<td><c:out value="${req.id}" /></td>
						<td><c:out value="${req.fullname}" /></td>
						<td><c:out value="${req.email}" /></td>
						<td><c:out value="${req.message}" /></td>
						<td><c:out value="${req.createdAt}"/></td>
						<td><c:out value="${req.updatedAt}"/></td>
						<td><a
							href="${pageContext.request.contextPath}
							/admin/contact/archive?id=${req.id}">
								Archive </a></td>
					</tr>
				</c:forEach>
			</c:when>
			<c:otherwise>
				<tr>
					<td colspan="5">No Active Requests</td>
				</tr>
			</c:otherwise>
		</c:choose>
	</table>
	<h2>Archived Requests (${fn:length(archivedRequests)})</h2>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Message</th>
			<th>TimeStamp</th>
			<th>UpdatedAt</th>
			
			<th>Status</th>
		</tr>
		<c:choose>
			<c:when test="${not empty archivedRequests}">
				<c:forEach var="req" items="${archivedRequests}">
					<tr>
						<td><c:out value="${req.id}" /></td>
						<td><c:out value="${req.fullname}" /></td>
						<td><c:out value="${req.email}" /></td>
						<td><c:out value="${req.message}" /></td>
						<td><c:out value="${req.createdAt}"/></td>
						<td><c:out value="${req.updatedAt }"/></td>
						<td>Archived</td>
					</tr>
				</c:forEach>
			</c:when>
			<c:otherwise>
				<tr>
					<td colspan="5">No Archived Requests</td>
				</tr>
			</c:otherwise>
		</c:choose>
	</table>
</body>
</html>


