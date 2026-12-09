<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String pageName = (String) request.getAttribute("pageName");
    if (pageName == null || pageName.isBlank()) {
        pageName = "home";
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Flora Archive</title>
    <link rel="icon" href="${pageContext.request.contextPath}/favicon.svg" type="image/svg+xml">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/styles.css?v=5" rel="stylesheet" id="app-css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=DM+Serif+Display&family=Source+Sans+3:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body data-page="<%= pageName %>">
    <div id="site-header"></div>
    <main id="page-content"></main>
    <div id="site-footer"></div>
    <script>
    (function () {
      const page = document.body.dataset.page;
      const ctx = "${pageContext.request.contextPath}";
      const scripts = [
        "https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js",
        ctx + "/assets/js/api.js?v=5",
        ctx + "/assets/js/layout.js?v=5",
        ctx + "/assets/js/pages/" + page + ".js?v=5"
      ];
      let index = 0;
      const loadNext = () => {
        if (index >= scripts.length) return;
        const src = scripts[index];
        const script = document.createElement("script");
        script.src = src;
        script.onload = () => { index += 1; loadNext(); };
        script.onerror = () => {
          if (src.includes("chart.js")) {
            index += 1;
            loadNext();
            return;
          }
          document.getElementById("page-content").innerHTML = '<section class="container section-space"><div class="empty-state">Unable to load page script. Please refresh the page.</div></section>';
        };
        document.body.appendChild(script);
      };
      loadNext();
    })();
    </script>
    <script defer src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
