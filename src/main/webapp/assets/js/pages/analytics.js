const init = async () => {
  await initLayout("Field Notes | Flora Archive");
  const ctx = getContextPath();
  const analytics = await fetchJson(`${ctx}/api/analytics`);

  document.getElementById("page-content").innerHTML = `
    <section class="page-band">
      <div class="container">
        <p class="eyebrow">Collection intelligence</p>
        <h1>Field notes &amp; distribution</h1>
        <p class="page-intro">Statistical overview of the Flora Archive, showing how species are distributed across families, habitats, seasons, and countries.</p>
      </div>
    </section>
    <section class="container section-space">
      ${statGrid([
        { value: analytics.totalFlowers, label: "Total flowers" },
        { value: analytics.totalFamilies, label: "Total families" },
        { value: analytics.totalHabitats, label: "Total habitats" },
        { value: analytics.totalCountries, label: "Total countries" }
      ], true)}
      <div class="row g-4 mt-2">
        <div class="col-lg-6"><div class="chart-panel"><h2>Flowers by family</h2><div class="chart-box"><canvas id="chart-family"></canvas></div></div></div>
        <div class="col-lg-6"><div class="chart-panel"><h2>Flowers by habitat</h2><div class="chart-box"><canvas id="chart-habitat"></canvas></div></div></div>
        <div class="col-lg-6"><div class="chart-panel"><h2>Flowers by season</h2><div class="chart-box"><canvas id="chart-season"></canvas></div></div></div>
        <div class="col-lg-6"><div class="chart-panel"><h2>Flowers by country</h2><div class="chart-box"><canvas id="chart-country"></canvas></div></div></div>
      </div>
    </section>`;

  const family = mapToChartData(analytics.flowersByFamily);
  const habitat = mapToChartData(analytics.flowersByHabitat);
  const season = mapToChartData(analytics.flowersBySeason);
  const country = mapToChartData(analytics.flowersByCountry);

  renderChart(document.getElementById("chart-family"), "bar", family.labels, family.values);
  renderChart(document.getElementById("chart-habitat"), "doughnut", habitat.labels, habitat.values);
  renderChart(document.getElementById("chart-season"), "bar", season.labels, season.values);
  renderChart(document.getElementById("chart-country"), "bar", country.labels, country.values);
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
