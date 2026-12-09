async function initLayout(pageTitle) {
  document.title = pageTitle;
  const ctx = getContextPath();
  const session = await fetchJson(`${ctx}/api/session`);

  const navAuth = session.authenticated
    ? `
      <span class="small text-muted">${escapeHtml(session.researcher.fullName)}</span>
      <a class="btn btn-success btn-sm" href="${ctx}/researcher/dashboard">Dashboard</a>
      <a class="btn btn-outline-secondary btn-sm" href="${ctx}/logout">Logout</a>`
    : `<a class="btn btn-outline-success btn-sm" href="${ctx}/login">Researcher Login</a>`;

  document.getElementById("site-header").innerHTML = `
    <nav class="navbar navbar-expand-lg bg-white border-bottom sticky-top">
      <div class="container">
        <a class="navbar-brand fw-semibold" href="${ctx}/home">
          <span class="brand-mark">Flora</span> Archive
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav" aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="mainNav">
          <ul class="navbar-nav me-auto mb-2 mb-lg-0">
            <li class="nav-item"><a class="nav-link" href="${ctx}/home">Home</a></li>
            <li class="nav-item"><a class="nav-link" href="${ctx}/search">Explore</a></li>
            <li class="nav-item"><a class="nav-link" href="${ctx}/analytics">Field Notes</a></li>
          </ul>
          <div class="d-flex gap-2 align-items-center">${navAuth}</div>
        </div>
      </div>
    </nav>`;

  document.getElementById("site-footer").innerHTML = `
    <footer class="site-footer border-top">
      <div class="container">
        <div class="footer-grid">
          <div>
            <p class="footer-brand">Flora Archive</p>
            <p class="footer-copy">A botanical encyclopedia documenting flower species across taxonomy, habitat, distribution, and cultural history.</p>
          </div>
          <div>
            <p class="footer-label">Explore</p>
            <a href="${ctx}/search">Species search</a>
            <a href="${ctx}/analytics">Collection data</a>
          </div>
          <div>
            <p class="footer-label">Research</p>
            <a href="${ctx}/login">Researcher login</a>
          </div>
        </div>
        <p class="footer-meta">Flower Species Information Management System</p>
      </div>
    </footer>`;
}
