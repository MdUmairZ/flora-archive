<%-- Researcher shortcut page for adding a flower. Redirect keeps authentication enforced. --%>
<%
response.sendRedirect(request.getContextPath() + "/researcher/flower-form");
%>
