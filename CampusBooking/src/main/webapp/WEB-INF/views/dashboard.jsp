<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.campus.model.Resource" %>
<%@ include file="header.jspf" %>
<h2>Welcome, <%= Html.esc(_u.getName()) %></h2>
<div class="card">
  <h3>Available Resources</h3>
  <table>
    <tr><th>Name</th><th>Type</th><th>Capacity</th><th>Location</th><th></th></tr>
    <%
      List<Resource> list = (List<Resource>) request.getAttribute("resources");
      for (Resource r : list) {
    %>
    <tr>
      <td><%= Html.esc(r.getName()) %></td>
      <td><%= Html.esc(r.getType()) %></td>
      <td><%= r.getCapacity() %></td>
      <td><%= Html.esc(r.getLocation()) %></td>
      <td><a class="btn" href="<%= cp %>/book?resourceId=<%= r.getId() %>">Book</a></td>
    </tr>
    <% } %>
  </table>
</div>
<%@ include file="footer.jspf" %>
