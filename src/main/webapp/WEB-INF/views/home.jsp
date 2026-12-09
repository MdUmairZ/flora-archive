<%
request.setAttribute("pageName", "home");
request.getRequestDispatcher("/WEB-INF/views/app.jsp").forward(request, response);
%>
