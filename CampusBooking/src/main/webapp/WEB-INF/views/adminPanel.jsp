<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.campus.model.Booking, com.campus.model.Resource" %>
<%@ include file="header.jspf" %>
<h2>Admin Panel</h2>

<div class="card">
  <h3>All Booking Requests</h3>
  <table>
    <tr><th>User</th><th>Resource</th><th>Date</th><th>Time</th><th>Purpose</th><th>Status</th><th>Action</th></tr>
    <%
      List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
      for (Booking b : bookings) {
    %>
    <tr>
      <td><%= Html.esc(b.getUserName()) %></td>
      <td><%= Html.esc(b.getResourceName()) %></td>
      <td><%= b.getBookingDate() %></td>
      <td><%= b.getStartTime() %> - <%= b.getEndTime() %></td>
      <td><%= Html.esc(b.getPurpose()) %></td>
      <td><span class="st <%= b.getStatus() %>"><%= b.getStatus() %></span></td>
      <td>
        <% if ("PENDING".equals(b.getStatus())) { %>
          <form class="inline" method="post" action="<%= cp %>/admin">
            <input type="hidden" name="bookingId" value="<%= b.getId() %>">
            <button class="green" name="action" value="approve">Approve</button>
            <button class="red" name="action" value="reject">Reject</button>
          </form>
        <% } %>
      </td>
    </tr>
    <% } %>
  </table>
</div>

<div class="card">
  <h3>Add Resource</h3>
  <form method="post" action="<%= cp %>/admin">
    <input type="hidden" name="action" value="addResource">
    <label>Name</label><input name="name" required>
    <label>Type</label><input name="type" placeholder="Lab / Seminar Hall / Equipment" required>
    <label>Capacity</label><input type="number" name="capacity" min="1" required>
    <label>Location</label><input name="location">
    <br><br><button type="submit">Add Resource</button>
  </form>
</div>

<div class="card">
  <h3>Existing Resources</h3>
  <table>
    <tr><th>Name</th><th>Type</th><th>Capacity</th><th>Location</th></tr>
    <% for (Resource r : (List<Resource>) request.getAttribute("resources")) { %>
    <tr>
      <td><%= Html.esc(r.getName()) %></td><td><%= Html.esc(r.getType()) %></td>
      <td><%= r.getCapacity() %></td><td><%= Html.esc(r.getLocation()) %></td>
    </tr>
    <% } %>
  </table>
</div>
<%@ include file="footer.jspf" %>
