const init = async () => {
  await initLayout("Manage Classifications | Flora Archive");
  const ctx = getContextPath();
  const data = await fetchJson(`${ctx}/api/researcher/classifications`);
  const classifications = data.classifications;

  const tables = Object.entries(classifications).map(([key, items]) => `
    <div class="col-lg-6">
      <div class="table-panel h-100">
        <h2 class="panel-title text-capitalize">${escapeHtml(key)}</h2>
        <div class="table-responsive">
          <table class="table table-sm align-middle mb-0">
            <thead><tr><th>Name</th><th>Detail</th></tr></thead>
            <tbody>
              ${items.map((item) => `
                <tr>
                  <td>${item.hexCode ? `<span class="swatch" style="background:${escapeHtml(item.hexCode)}"></span>` : ""}${escapeHtml(item.name)}</td>
                  <td class="text-muted">${escapeHtml(item.detail || item.hexCode || "")}</td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>
    </div>`).join("");

  document.getElementById("page-content").innerHTML = `
    <section class="page-band">
      <div class="container d-flex flex-column flex-md-row justify-content-between gap-3 align-items-md-end">
        <div>
          <p class="eyebrow">Taxonomy and filters</p>
          <h1>Manage classifications</h1>
        </div>
        <a class="btn btn-outline-success" href="${ctx}/researcher/dashboard">Back to dashboard</a>
      </div>
    </section>
    <section class="container section-space">
      <div class="editor-panel mb-4">
        <form method="post" action="${ctx}/researcher/classifications" class="row g-3">
          <div class="col-md-3">
            <label class="form-label">Type</label>
            <select class="form-select" name="type" required>
              <option value="family">Family</option>
              <option value="habitat">Habitat</option>
              <option value="country">Country</option>
              <option value="season">Season</option>
              <option value="color">Color</option>
              <option value="tag">Tag</option>
            </select>
          </div>
          <div class="col-md-4">
            <label class="form-label">Name</label>
            <input class="form-control" name="name" required>
          </div>
          <div class="col-md-4">
            <label class="form-label">Description, region, hex code, or season order</label>
            <input class="form-control" name="detail" placeholder="#AABBCC or short note">
          </div>
          <div class="col-md-1 d-flex align-items-end">
            <button class="btn btn-success w-100" type="submit">Add</button>
          </div>
        </form>
      </div>
      <div class="row g-4">${tables}</div>
    </section>`;
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
