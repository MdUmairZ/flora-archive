const init = async () => {
  const ctx = getContextPath();
  const params = readQueryParams();
  const data = await fetchJson(`${ctx}/api/flower?id=${encodeURIComponent(params.id || "")}`);

  if (data.notFound) {
    await initLayout("Flower Not Found | Flora Archive");
    document.getElementById("page-content").innerHTML = `
      <section class="container section-space">
        <div class="empty-state">The requested flower record could not be found.</div>
      </section>`;
    return;
  }

  const flower = data.flower;
  await initLayout(`${flower.commonName} | Flora Archive`);

  const colorPills = flower.colors.map((item) =>
    `<span class="color-pill"><i style="background:${escapeHtml(item.hexCode)}"></i>${escapeHtml(item.name)}</span>`
  ).join("");

  const joinNames = (items) => items.map((item) => escapeHtml(item.name)).join(", ");

  document.getElementById("page-content").innerHTML = `
    <section class="detail-hero">
      <div class="container">
        <p class="eyebrow">${escapeHtml(flower.familyName)}</p>
        <h1 class="detail-title">${escapeHtml(flower.commonName)}</h1>
        <p class="scientific detail-scientific"><em>${escapeHtml(flower.scientificName)}</em></p>
      </div>
    </section>
    <section class="container section-space">
      <div class="row g-5">
        <div class="col-lg-5">
          <img class="detail-image" src="${imageUrl(flower.imagePath)}" alt="${escapeHtml(flower.commonName)}">
        </div>
        <div class="col-lg-7">
          <div class="detail-lead info-panel">
            <h2>Species profile</h2>
            <p class="lead">${escapeHtml(flower.description)}</p>
          </div>
          <div class="meta-grid">
            <div><span>Blooming season</span><strong>${escapeHtml(flower.seasonName)}</strong></div>
            <div><span>Family</span><strong>${escapeHtml(flower.familyName)}</strong></div>
          </div>
          <div class="tag-row mt-4">${colorPills}</div>
        </div>
      </div>
      <div class="row g-4 mt-4">
        <div class="col-md-6">
          <div class="info-panel">
            <h2>Native habitats</h2>
            <p>${joinNames(flower.habitats)}</p>
          </div>
        </div>
        <div class="col-md-6">
          <div class="info-panel">
            <h2>Geographic range</h2>
            <p>${joinNames(flower.countries)}</p>
          </div>
        </div>
        <div class="col-md-6">
          <div class="info-panel highlight-panel">
            <h2>Field note</h2>
            <p>${escapeHtml(flower.funFact)}</p>
          </div>
        </div>
        <div class="col-md-6">
          <div class="info-panel">
            <h2>Cultural symbolism</h2>
            <p>${escapeHtml(flower.symbolism || "No symbolism recorded for this species.")}</p>
          </div>
        </div>
        <div class="col-md-6">
          <div class="info-panel">
            <h2>Medicinal &amp; traditional uses</h2>
            <p>${escapeHtml(flower.medicinalUses || "No medicinal use recorded for this species.")}</p>
          </div>
        </div>
        <div class="col-md-6">
          <div class="info-panel">
            <h2>Collection tags</h2>
            <div class="tag-row">${flower.tags.map((item) => `<span class="badge text-bg-success-subtle text-success">${escapeHtml(item.name)}</span>`).join("")}</div>
          </div>
        </div>
      </div>
    </section>`;
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
