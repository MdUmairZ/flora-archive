const ROUTES = [
  "/researcher/classifications",
  "/researcher/flower-form",
  "/researcher/dashboard",
  "/researcher/save-flower",
  "/researcher/delete-flower",
  "/home",
  "/search",
  "/analytics",
  "/flower",
  "/login",
  "/logout"
];

function getContextPath() {
  const path = window.location.pathname;
  for (const route of ROUTES) {
    if (path.endsWith(route)) {
      return path.slice(0, -route.length);
    }
  }
  if (path.endsWith("/")) {
    return path.slice(0, -1);
  }
  return "";
}

function asset(path) {
  return `${getContextPath()}${path}`;
}

function escapeHtml(value) {
  if (value == null) {
    return "";
  }
  return String(value)
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll("\"", "&quot;")
    .replaceAll("'", "&#39;");
}

function imageUrl(imagePath) {
  if (!imagePath) {
    return asset("/assets/img/flower-placeholder.svg");
  }
  return asset(`/images/flowers/${encodeURIComponent(imagePath)}`);
}

document.addEventListener("error", (event) => {
  if (event.target instanceof HTMLImageElement &&
      event.target.getAttribute("src")?.startsWith(asset("/images/flowers/"))) {
    event.target.src = imageUrl(null);
  }
}, true);

async function fetchJson(url) {
  const response = await fetch(url, { credentials: "include" });
  if (!response.ok) {
    throw new Error(`Request failed: ${response.status}`);
  }
  return response.json();
}

function flowerCard(flower, options = {}) {
  const linkText = options.linkText || "View details";
  const showSeason = options.showSeason !== false;
  const searchData = `${flower.commonName} ${flower.scientificName} ${flower.familyName}`.toLowerCase();
  const detailUrl = asset(`/flower?id=${encodeURIComponent(flower.flowerId)}`);
  return `
    <div class="col-md-6 col-xl-4 flower-result" data-flower-search="${escapeHtml(searchData)}">
      <article class="flower-card h-100">
        <img src="${imageUrl(flower.imagePath)}" alt="${escapeHtml(flower.commonName)}">
        <div class="flower-card-body">
          <div class="d-flex justify-content-between gap-2 mb-2">
            <span class="badge text-bg-light">${escapeHtml(flower.familyName)}</span>
            ${showSeason ? `<span class="badge text-bg-success-subtle text-success">${escapeHtml(flower.seasonName)}</span>` : ""}
          </div>
          <h3>${escapeHtml(flower.commonName)}</h3>
          <p class="scientific"><em>${escapeHtml(flower.scientificName)}</em></p>
          <p>${escapeHtml(flower.description)}</p>
          <a class="btn btn-sm btn-outline-success" href="${detailUrl}">${escapeHtml(linkText)}</a>
        </div>
      </article>
    </div>`;
}

function statGrid(stats, wide = false) {
  const items = stats.map((item) => `
    <div>
      <strong>${item.value}</strong>
      <span>${escapeHtml(item.label)}</span>
    </div>`).join("");
  return `<div class="stat-grid${wide ? " stat-grid-wide" : ""}">${items}</div>`;
}

function mapToChartData(mapObject) {
  const labels = Object.keys(mapObject);
  const values = labels.map((label) => mapObject[label]);
  return { labels, values };
}

function renderChart(canvas, type, labels, values) {
  if (!window.Chart) {
    return;
  }
  canvas.style.display = "block";
  canvas.style.width = "100%";
  canvas.style.height = "280px";
  const palette = ["#2f6f4e", "#8a9a5b", "#c78f43", "#b75b68", "#5f7f9d", "#7b5e8e", "#4f8c83", "#d0a04f", "#6a7f55", "#9b6b52", "#54768d", "#a65d7a"];
  new Chart(canvas, {
    type,
    data: {
      labels,
      datasets: [{
        data: values,
        backgroundColor: palette,
        borderColor: "#ffffff",
        borderWidth: type === "doughnut" ? 2 : 0,
        borderRadius: type === "bar" ? 4 : 0
      }]
    },
    options: {
      responsive: true,
      maintainAspectRatio: false,
      resizeDelay: 150,
      plugins: {
        legend: { display: type !== "bar", position: "bottom" }
      },
      scales: type === "bar" ? {
        y: { beginAtZero: true, ticks: { precision: 0 } },
        x: { ticks: { maxRotation: 45, minRotation: 0 } }
      } : {}
    }
  });
}

function buildSelectOptions(items, selectedId) {
  return items.map((item) => {
    const selected = selectedId != null && Number(selectedId) === item.id ? " selected" : "";
    return `<option value="${item.id}"${selected}>${escapeHtml(item.name)}</option>`;
  }).join("");
}

function readQueryParams() {
  const params = new URLSearchParams(window.location.search);
  return Object.fromEntries(params.entries());
}
