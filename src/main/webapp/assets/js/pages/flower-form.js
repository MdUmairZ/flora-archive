function containsId(items, id) {
  return items.some((item) => item.id === id);
}

function buildMultiSelect(items, selectedItems, name) {
  return items.map((item) => {
    const selected = containsId(selectedItems, item.id) ? " selected" : "";
    return `<option value="${item.id}"${selected}>${escapeHtml(item.name)}</option>`;
  }).join("");
}

const init = async () => {
  const ctx = getContextPath();
  const params = readQueryParams();
  const query = params.id ? `?id=${encodeURIComponent(params.id)}` : "";
  const data = await fetchJson(`${ctx}/api/researcher/flower-form${query}`);
  const editing = data.mode === "edit";
  const flower = data.flower || {
    flowerId: 0,
    commonName: "",
    scientificName: "",
    familyId: 0,
    seasonId: 0,
    description: "",
    medicinalUses: "",
    funFact: "",
    symbolism: "",
    imagePath: "",
    habitats: [],
    countries: [],
    colors: [],
    tags: []
  };
  const { classifications } = data;

  await initLayout(`${editing ? "Edit Flower" : "Add Flower"} | Flora Archive`);

  document.getElementById("page-content").innerHTML = `
    <section class="page-band">
      <div class="container">
        <p class="eyebrow">Flower management</p>
        <h1>${editing ? "Edit flower" : "Add flower"}</h1>
      </div>
    </section>
    <section class="container section-space">
      <form class="editor-panel" method="post" enctype="multipart/form-data" action="${ctx}/researcher/save-flower">
        <input type="hidden" name="flowerId" value="${flower.flowerId || 0}">
        <div class="row g-4">
          <div class="col-lg-8">
            <div class="row g-3">
              <div class="col-md-6"><label class="form-label">Common name</label><input class="form-control" name="commonName" value="${escapeHtml(flower.commonName)}" required></div>
              <div class="col-md-6"><label class="form-label">Scientific name</label><input class="form-control" name="scientificName" value="${escapeHtml(flower.scientificName)}" required></div>
              <div class="col-md-6"><label class="form-label">Family</label><select class="form-select" name="familyId" required><option value="">Choose</option>${buildSelectOptions(classifications.families, flower.familyId)}</select></div>
              <div class="col-md-6"><label class="form-label">Blooming season</label><select class="form-select" name="seasonId" required><option value="">Choose</option>${buildSelectOptions(classifications.seasons, flower.seasonId)}</select></div>
              <div class="col-12"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="5" required>${escapeHtml(flower.description)}</textarea></div>
              <div class="col-md-6"><label class="form-label">Medicinal uses</label><textarea class="form-control" name="medicinalUses" rows="4">${escapeHtml(flower.medicinalUses || "")}</textarea></div>
              <div class="col-md-6"><label class="form-label">Symbolism</label><textarea class="form-control" name="symbolism" rows="4">${escapeHtml(flower.symbolism || "")}</textarea></div>
              <div class="col-12"><label class="form-label">Fun fact</label><textarea class="form-control" name="funFact" rows="3" required>${escapeHtml(flower.funFact || "")}</textarea></div>
            </div>
          </div>
          <div class="col-lg-4">
            <div class="side-panel">
              <label class="form-label">Flower image</label>
              <img class="form-preview" src="${imageUrl(flower.imagePath)}" alt="Current flower image">
              <input class="form-control mt-3" type="file" name="flowerImage" accept=".jpg,.webp">
              <p class="small text-muted mt-2">Images are stored locally in <code>/images/flowers/</code>.</p>
            </div>
          </div>
          <div class="col-md-6 col-xl-3"><label class="form-label">Habitats</label><select class="form-select multi-select" name="habitatIds" multiple required>${buildMultiSelect(classifications.habitats, flower.habitats, "habitatIds")}</select></div>
          <div class="col-md-6 col-xl-3"><label class="form-label">Countries</label><select class="form-select multi-select" name="countryIds" multiple required>${buildMultiSelect(classifications.countries, flower.countries, "countryIds")}</select></div>
          <div class="col-md-6 col-xl-3"><label class="form-label">Colors</label><select class="form-select multi-select" name="colorIds" multiple required>${buildMultiSelect(classifications.colors, flower.colors, "colorIds")}</select></div>
          <div class="col-md-6 col-xl-3"><label class="form-label">Tags</label><select class="form-select multi-select" name="tagIds" multiple>${buildMultiSelect(classifications.tags, flower.tags, "tagIds")}</select></div>
        </div>
        <div class="d-flex justify-content-end gap-2 mt-4">
          <a class="btn btn-outline-secondary" href="${ctx}/researcher/dashboard">Cancel</a>
          <button class="btn btn-success" type="submit">Save flower</button>
        </div>
      </form>
    </section>`;
};

if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", init);
} else {
  init();
}
