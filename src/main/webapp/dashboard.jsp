<%-- Researcher shortcut page. Redirect is used so the authentication filter runs. --%>
<%
response.sendRedirect(request.getContextPath() + "/researcher/dashboard");
%>
