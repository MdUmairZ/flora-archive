const init = async () => {
  await initLayout("Search Flowers | Flora Archive");
  const ctx = getContextPath();
  const params = readQueryParams();
  const query = new URLSearchParams(params).toString();
  const data = await fetchJson(`${ctx}/api/search${query ? `?${query}` : ""}`);
  const { flowers, filter, classifications } = data;

  document.getElementById("page-content").innerHTML = `
    <section class="page-band">
      <div class="container">
        <p class="eyebrow">Species explorer</p>
        <h1>Search the archive</h1>
        <p class="page-intro">Filter by taxonomy, geography, color, season, or keyword to find species across the collection.</p>
      </div>
    </section>
    <section class="container section-space">
      <form class="filter-panel" method="get" action="${ctx}/search" id="search-form">
        <div class="row g-3">
          <div class="col-lg-4">
            <label class="form-label">Search</label>
            <input class="form-control" name="q" value="${escapeHtml(filter.query || "")}" placeholder="Rose, Rosa, Rosaceae">
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Family</label>
            <select class="form-select" name="familyId"><option value="">All</option>${buildSelectOptions(classifications.families, filter.familyId)}</select>
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Habitat</label>
            <select class="form-select" name="habitatId"><option value="">All</option>${buildSelectOptions(classifications.habitats, filter.habitatId)}</select>
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Country</label>
            <select class="form-select" name="countryId"><option value="">All</option>${buildSelectOptions(classifications.countries, filter.countryId)}</select>
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Color</label>
            <select class="form-select" name="colorId"><option value="">All</option>${buildSelectOptions(classifications.colors, filter.colorId)}</select>
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Season</label>
            <select class="form-select" name="seasonId"><option value="">All</option>${buildSelectOptions(classifications.seasons, filter.seasonId)}</select>
          </div>
          <div class="col-md-4 col-lg-2">
            <label class="form-label">Tag</label>
            <select class="form-select" name="tagId"><option value="">All</option>${buildSelectOptions(classifications.tags, filter.tagId)}</select>
          </div>
          <div class="col-md-8 col-lg-8 d-flex align-items-end gap-2">
            <button class="btn btn-success" type="submit">Apply filters</button>
            <a class="btn btn-outline-secondary" href="${ctx}/search">Reset</a>
            <span class="ms-auto text-muted small" id="result-count">${flowers.length} result${flowers.length === 1 ? "" : "s"}</span>
          </div>
        </div>
      </form>
      <div class="row g-4 mt-2" id="flower-results">
        <div class="col-12 d-none" id="liveSearchEmpty"><div class="empty-state">No flowers match your typed search.</div></div>
      </div>
    </section>`;

  const results = document.getElementById("flower-results");
  const cardsHtml = flowers.length === 0
    ? `<div class="col-12"><div class="empty-state">No flowers matched the selected criteria.</div></div>`
    : flowers.map((flower) => flowerCard(flower, { linkText: "Open record", showSeason: false })).join("");
  results.insertAdjacentHTML("beforeend", cardsHtml);

  const liveSearchInput = document.querySelector('form.filter-panel input[name="q"]');
  const liveSearchCards = Array.from(document.querySelectorAll(".flower-result"));
  const liveSearchEmpty = document.getElementById("liveSearchEmpty");

  if (liveSearchInput && liveSearchCards.length > 0) {
    const applyLiveSearch = () => {
      const q = liveSearchInput.value.trim().toLowerCase();
      let visible = 0;
      liveSearchCards.forEach((card) => {
        const matches = card.dataset.flowerSearch.includes(q);
        card.classList.toggle("d-none", !matches);
        if (matches) {
          visible += 1;
        }
      });
      if (liveSearchEmpty) {
        liveSearchEmpty.classList.toggle("d-none", visible !== 0);
      }
    };
    liveSearchInput.addEventListener("input", applyLiveSearch);
    applyLiveSearch();
  }
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
