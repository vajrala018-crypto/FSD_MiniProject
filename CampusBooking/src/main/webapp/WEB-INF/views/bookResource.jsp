<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, java.time.LocalDate, com.campus.model.Resource" %>
<%@ include file="header.jspf" %>
<div class="card">
  <h2>Book a Resource</h2>
  <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= Html.esc(request.getAttribute("error")) %></div>
  <% } %>
  <%
    List<Resource> list = (List<Resource>) request.getAttribute("resources");
    String selected = (String) request.getAttribute("selected");
  %>
  <form method="post" action="<%= cp %>/book">
    <label>Resource</label>
    <select name="resourceId" required>
      <% for (Resource r : list) { %>
        <option value="<%= r.getId() %>" <%= String.valueOf(r.getId()).equals(selected) ? "selected" : "" %>>
          <%= Html.esc(r.getName()) %> (<%= Html.esc(r.getType()) %>, cap <%= r.getCapacity() %>)
        </option>
      <% } %>
    </select>
    <label>Date</label>
    <input type="date" name="date" min="<%= LocalDate.now() %>" value="<%= Html.esc(request.getParameter("date")) %>" required>
    <label>Start time</label><input type="time" name="startTime" value="<%= Html.esc(request.getParameter("startTime")) %>" required>
    <label>End time</label><input type="time" name="endTime" value="<%= Html.esc(request.getParameter("endTime")) %>" required>
    <label>Purpose</label><textarea name="purpose" rows="3" maxlength="250" required><%= Html.esc(request.getParameter("purpose")) %></textarea>
    <br><br><button type="submit">Submit Request</button>
  </form>
</div>
<%@ include file="footer.jspf" %>
