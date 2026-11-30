const API = "/api/v1/patients";
let currentPatients = [];

const $ = (id) => document.getElementById(id);

function showAlert(message, type = "success") {
  $("alertArea").innerHTML = `<div class="alert alert-${type} alert-dismissible fade show" role="alert">
    ${escapeHtml(message)}<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button></div>`;
  // Bootstrap's dismiss styling works when its JS bundle is present; alert still remains readable without it.
}

function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, (ch) => ({
    "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#039;"
  })[ch]);
}

async function apiRequest(url, options = {}) {
  const response = await fetch(url, {
    ...options,
    headers: { "Content-Type": "application/json", ...(options.headers || {}) }
  });
  if (response.status === 204) return null;
  const data = await response.json().catch(() => ({}));
  if (!response.ok) {
    const details = data.details ? Object.values(data.details).join(", ") : data.message || data.error || "Request failed";
    throw new Error(details);
  }
  return data;
}

function renderPatients(patients) {
  currentPatients = patients;
  $("patientTableBody").innerHTML = patients.length ? patients.map(p => `
    <tr>
      <td>${p.patientId}</td><td>${escapeHtml(p.patientName)}</td><td>${p.age}</td>
      <td>${escapeHtml(p.gender)}</td><td>${escapeHtml(p.admissionDate)}</td>
      <td>${escapeHtml(p.ailment)}</td><td>${escapeHtml(p.assignedDoctor)}</td>
      <td class="text-nowrap">
        <button class="btn btn-sm btn-outline-primary action-btn" onclick="editPatient(${p.patientId})">Edit</button>
        <button class="btn btn-sm btn-outline-danger action-btn" onclick="deletePatient(${p.patientId})">Delete</button>
      </td>
    </tr>`).join("") :
    '<tr><td colspan="8" class="text-center text-secondary py-4">No patient records found.</td></tr>';
  $("recordCount").textContent = `${patients.length} record(s)`;
  $("shownPatients").textContent = patients.length;
}

async function loadPatients() {
  try {
    const patients = await apiRequest(API);
    renderPatients(patients);
    $("totalPatients").textContent = patients.length;
    $("totalDoctors").textContent = new Set(patients.map(p => p.assignedDoctor.toLowerCase())).size;
  } catch (error) { showAlert(error.message, "danger"); }
}

function resetForm() {
  $("patientForm").reset();
  $("patientId").value = "";
  $("formTitle").textContent = "Add New Patient";
  $("saveBtn").textContent = "Save Patient";
}

async function editPatient(id) {
  try {
    const p = await apiRequest(`${API}/${id}`);
    $("patientId").value = p.patientId;
    $("patientName").value = p.patientName;
    $("age").value = p.age;
    $("gender").value = p.gender;
    $("admissionDate").value = p.admissionDate;
    $("ailment").value = p.ailment;
    $("assignedDoctor").value = p.assignedDoctor;
    $("formTitle").textContent = `Update Patient #${id}`;
    $("saveBtn").textContent = "Update Patient";
    $("formCard").scrollIntoView({ behavior: "smooth" });
  } catch (error) { showAlert(error.message, "danger"); }
}

async function deletePatient(id) {
  if (!confirm(`Are you sure you want to delete patient #${id}?`)) return;
  try {
    await apiRequest(`${API}/${id}`, { method: "DELETE" });
    showAlert("Patient deleted successfully.");
    await loadPatients();
  } catch (error) { showAlert(error.message, "danger"); }
}

$("patientForm").addEventListener("submit", async (event) => {
  event.preventDefault();
  const id = $("patientId").value;
  const payload = {
    patientName: $("patientName").value.trim(),
    age: Number($("age").value),
    gender: $("gender").value,
    admissionDate: $("admissionDate").value,
    ailment: $("ailment").value.trim(),
    assignedDoctor: $("assignedDoctor").value.trim()
  };
  if (payload.age < 0 || payload.age > 120) {
    showAlert("Age must be between 0 and 120.", "danger"); return;
  }
  try {
    await apiRequest(id ? `${API}/${id}` : API, {
      method: id ? "PUT" : "POST",
      body: JSON.stringify(payload)
    });
    showAlert(id ? "Patient updated successfully." : "Patient added successfully.");
    resetForm();
    await loadPatients();
  } catch (error) { showAlert(error.message, "danger"); }
});

$("newPatientBtn").addEventListener("click", () => {
  resetForm();
  $("formCard").scrollIntoView({ behavior: "smooth" });
});
$("cancelEditBtn").addEventListener("click", resetForm);
$("allPatientsBtn").addEventListener("click", loadPatients);

$("dateReportBtn").addEventListener("click", async () => {
  const start = $("startDate").value, end = $("endDate").value;
  if (!start || !end) { showAlert("Select both admission dates.", "warning"); return; }
  try { renderPatients(await apiRequest(`${API}/reports/admissions?start=${encodeURIComponent(start)}&end=${encodeURIComponent(end)}`)); }
  catch (error) { showAlert(error.message, "danger"); }
});

$("ailmentReportBtn").addEventListener("click", async () => {
  const ailment = $("ailmentSearch").value.trim();
  if (!ailment) { showAlert("Enter an ailment to search.", "warning"); return; }
  try { renderPatients(await apiRequest(`${API}/reports/ailment?ailment=${encodeURIComponent(ailment)}`)); }
  catch (error) { showAlert(error.message, "danger"); }
});

$("doctorReportBtn").addEventListener("click", async () => {
  const doctor = $("doctorSearch").value.trim();
  if (!doctor) { showAlert("Enter a doctor name to search.", "warning"); return; }
  try { renderPatients(await apiRequest(`${API}/reports/doctor?doctor=${encodeURIComponent(doctor)}`)); }
  catch (error) { showAlert(error.message, "danger"); }
});

$("doctorCountsBtn").addEventListener("click", async () => {
  try {
    const counts = await apiRequest(`${API}/reports/doctor-counts`);
    $("doctorCounts").textContent = Object.keys(counts).length
      ? Object.entries(counts).map(([doctor, count]) => `${doctor}: ${count} patient(s)`).join("\n")
      : "No patient records available.";
    $("doctorCounts").classList.remove("d-none");
  } catch (error) { showAlert(error.message, "danger"); }
});

loadPatients();
