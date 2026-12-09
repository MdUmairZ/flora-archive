<%-- Researcher shortcut page for editing a flower. Keeps the id query parameter. --%>
<%
String id = request.getParameter("id");
String target = request.getContextPath() + "/researcher/flower-form" + (id == null ? "" : "?id=" + java.net.URLEncoder.encode(id, java.nio.charset.StandardCharsets.UTF_8));
response.sendRedirect(target);
%>
