const init = async () => {
  await initLayout("Researcher Dashboard | Flora Archive");
  const ctx = getContextPath();
  const data = await fetchJson(`${ctx}/api/researcher/dashboard`);
  const { flowers, analytics } = data;

  document.getElementById("page-content").innerHTML = `
    <section class="page-band">
      <div class="container d-flex flex-column flex-md-row justify-content-between gap-3 align-items-md-end">
        <div>
          <p class="eyebrow">Researcher workspace</p>
          <h1>Dashboard</h1>
        </div>
        <div class="d-flex gap-2">
          <a class="btn btn-outline-success" href="${ctx}/researcher/classifications">Classifications</a>
          <a class="btn btn-success" href="${ctx}/researcher/flower-form">Add flower</a>
        </div>
      </div>
    </section>
    <section class="container section-space">
      ${statGrid([
        { value: analytics.totalFlowers, label: "Flowers" },
        { value: analytics.totalFamilies, label: "Families" },
        { value: analytics.totalHabitats, label: "Habitats" },
        { value: analytics.totalCountries, label: "Countries" }
      ], true)}
      <div class="table-panel mt-4">
        <div class="d-flex flex-column flex-md-row justify-content-between gap-3 align-items-md-center mb-3">
          <h2 class="panel-title mb-0">Flower records</h2>
          <input class="form-control" id="dashboard-flower-search" type="search" placeholder="Search flowers to edit" style="max-width: 360px;">
        </div>
        <div class="table-responsive">
          <table class="table align-middle">
            <thead><tr><th>Flower</th><th>Scientific name</th><th>Family</th><th>Season</th><th class="text-end">Actions</th></tr></thead>
            <tbody>
              ${flowers.map((flower) => `
                <tr data-flower-search="${escapeHtml(`${flower.commonName} ${flower.scientificName} ${flower.familyName} ${flower.seasonName}`.toLowerCase())}">
                  <td><strong>${escapeHtml(flower.commonName)}</strong></td>
                  <td><em>${escapeHtml(flower.scientificName)}</em></td>
                  <td>${escapeHtml(flower.familyName)}</td>
                  <td>${escapeHtml(flower.seasonName)}</td>
                  <td class="text-end">
                    <a class="btn btn-sm btn-outline-secondary" href="${ctx}/flower?id=${flower.flowerId}">View</a>
                    <a class="btn btn-sm btn-outline-success" href="${ctx}/researcher/flower-form?id=${flower.flowerId}">Edit</a>
                    <form class="d-inline" method="post" action="${ctx}/researcher/delete-flower" onsubmit="return confirm('Delete this flower record?');">
                      <input type="hidden" name="id" value="${flower.flowerId}">
                      <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                    </form>
                  </td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
        <div class="empty-state d-none" id="dashboard-search-empty">No flower records match your search.</div>
      </div>
    </section>`;

  const searchInput = document.getElementById("dashboard-flower-search");
  const rows = Array.from(document.querySelectorAll("tbody tr[data-flower-search]"));
  const empty = document.getElementById("dashboard-search-empty");
  if (searchInput) {
    searchInput.addEventListener("input", () => {
      const query = searchInput.value.trim().toLowerCase();
      let visible = 0;
      rows.forEach((row) => {
        const matches = row.dataset.flowerSearch.includes(query);
        row.classList.toggle("d-none", !matches);
        if (matches) visible += 1;
      });
      if (empty) empty.classList.toggle("d-none", visible !== 0);
    });
  }
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
