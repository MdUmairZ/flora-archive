<%-- Public shortcut page. Redirect is used to update the URL. --%>
<%
String id = request.getParameter("id");
response.sendRedirect(request.getContextPath() + "/flower" + (id == null ? "" : "?id=" + java.net.URLEncoder.encode(id, java.nio.charset.StandardCharsets.UTF_8)));
%>
