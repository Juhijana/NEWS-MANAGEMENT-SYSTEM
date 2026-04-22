<%@ page contentType="text/html; charset=UTF-8" %>
<%@ include file="navbar.jsp" %>

<div class="container">
<h2>Edit News</h2>

<form action="EditNewsServlet" method="post">
    <input type="hidden" name="id" value="<%= request.getParameter("id") %>">

    <input type="text" name="title" placeholder="New Title">
    <textarea name="content" placeholder="New Content"></textarea>
    <input type="text" name="author" placeholder="Author">

    <button>Update</button>
</form>
</div>