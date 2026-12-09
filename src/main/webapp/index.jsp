<%-- Public shortcut page. Redirect is used to update the URL so context path parsing works. --%>
<%
response.sendRedirect(request.getContextPath() + "/home");
%>
