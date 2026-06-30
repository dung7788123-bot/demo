<%@ page contentType="text/html;charset=UTF-8" %>

<h2>Club List</h2>

<a href="add">Add New Club</a>

<table border="1" cellpadding="10">

    <tr>
        <th>Code</th>
        <th>Name</th>
        <th>Category</th>
        <th>Status</th>
    </tr>

    <c:forEach items="${clubs}" var="c">

        <tr>
            <td>${c.clubCode}</td>
            <td>${c.clubName}</td>
            <td>${c.category}</td>
            <td>${c.status}</td>
        </tr>

    </c:forEach>

</table>