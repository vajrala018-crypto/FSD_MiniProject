<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.campus.model.Booking" %>
<%@ include file="header.jspf" %>
<h2>My Bookings</h2>
<% if (request.getParameter("msg") != null) { %>
  <div class="msg"><%= Html.esc(request.getParameter("msg")) %></div>
<% } %>
<div class="card">
  <table>
    <tr><th>Resource</th><th>Date</th><th>Time</th><th>Purpose</th><th>Status</th><th></th></tr>
    <%
      List<Booking> list = (List<Booking>) request.getAttribute("bookings");
      if (list.isEmpty()) {
    %>
      <tr><td colspan="6">No bookings yet.</td></tr>
    <% }
      for (Booking b : list) { %>
    <tr>
      <td><%= Html.esc(b.getResourceName()) %></td>
      <td><%= b.getBookingDate() %></td>
      <td><%= b.getStartTime() %> - <%= b.getEndTime() %></td>
      <td><%= Html.esc(b.getPurpose()) %></td>
      <td><span class="st <%= b.getStatus() %>"><%= b.getStatus() %></span></td>
      <td>
        <% if ("PENDING".equals(b.getStatus()) || "APPROVED".equals(b.getStatus())) { %>
          <form class="inline" method="post" action="<%= cp %>/cancel" onsubmit="return confirm('Cancel this booking?');">
            <input type="hidden" name="bookingId" value="<%= b.getId() %>">
            <button class="red" type="submit">Cancel</button>
          </form>
        <% } %>
      </td>
    </tr>
    <% } %>
  </table>
</div>
<%@ include file="footer.jspf" %>
