const init = async () => {
  await initLayout("Researcher Login | Flora Archive");
  const ctx = getContextPath();
  const params = readQueryParams();
  const error = params.error === "invalid"
    ? `<div class="alert alert-danger">Invalid researcher email or password.</div>`
    : "";

  document.getElementById("page-content").innerHTML = `
    <section class="login-band">
      <div class="container">
        <div class="login-panel">
          <p class="eyebrow">Researcher access</p>
          <h1>Sign in</h1>
          <p class="login-copy">Access the researcher workspace to catalog species, manage classifications, and maintain the archive.</p>
          ${error}
          <form method="post" action="${ctx}/login">
            <div class="mb-3">
              <label class="form-label">Email</label>
              <input class="form-control" type="email" name="email" required value="researcher@flowers.local">
            </div>
            <div class="mb-3">
              <label class="form-label">Password</label>
              <input class="form-control" type="password" name="password" required>
            </div>
            <button class="btn btn-success w-100" type="submit">Login</button>
          </form>
          <p class="small text-muted mt-3 mb-0">Demo password: <code>ChangeMe123!</code></p>
        </div>
      </div>
    </section>`;
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
