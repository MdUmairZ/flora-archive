const init = async () => {
  await initLayout("Flora Archive | Botanical Encyclopedia");
  const ctx = getContextPath();
  const data = await fetchJson(`${ctx}/api/home`);
  const analytics = data.analytics;

  document.getElementById("page-content").innerHTML = `
    <section class="hero-band">
      <div class="container">
        <div class="row align-items-center g-4">
          <div class="col-lg-7">
            <p class="eyebrow">Botanical field guide</p>
            <h1>Discover the world's flowering plants</h1>
            <p class="hero-copy">Flora Archive is a living encyclopedia of flower species, from common garden roses to rare alpine orchids. Explore taxonomy, native ranges, blooming seasons, and the stories behind each bloom.</p>
            <form class="hero-search" action="${ctx}/search" method="get">
              <input class="form-control form-control-lg" name="q" placeholder="Search by common name, scientific name, or family">
              <button class="btn btn-success btn-lg" type="submit">Search</button>
            </form>
          </div>
          <div class="col-lg-5">
            ${statGrid([
              { value: analytics.totalFlowers, label: "Documented species" },
              { value: analytics.totalFamilies, label: "Plant families" },
              { value: analytics.totalHabitats, label: "Habitat types" },
              { value: analytics.totalCountries, label: "Countries recorded" }
            ])}
          </div>
        </div>
      </div>
    </section>
    <section class="container section-space">
      <div class="d-flex justify-content-between align-items-end mb-4">
        <div>
          <p class="eyebrow">Featured collection</p>
          <h2 class="section-title">Recently cataloged species</h2>
        </div>
        <a class="btn btn-outline-success" href="${ctx}/search">Browse all species</a>
      </div>
      <div class="row g-4" id="featured-flowers"></div>
    </section>`;

  document.getElementById("featured-flowers").innerHTML = data.featuredFlowers
    .map((flower) => flowerCard(flower))
    .join("");
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
