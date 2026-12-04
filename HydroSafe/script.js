let selectedObservation = "";

const guidance = {
  "Clear": "Keep water in a clean, covered container and use a clean utensil when collecting it. Appearance alone cannot confirm that water is safe to drink.",
  "Cloudy": "Do not assume cloudy water is safe. Avoid drinking it until you have checked local official guidance or contacted your water supplier.",
  "Unusual colour": "Avoid using the water for drinking or food preparation until the cause is checked. Contact your water supplier or local public-health authority.",
  "Unusual smell": "Avoid drinking the water until it has been assessed. Report the unusual smell to your water supplier or local public-health authority."
};

function chooseObservation(button) {
  selectedObservation = button.dataset.observation;
  document.querySelectorAll(".choice").forEach(item => item.classList.remove("selected"));
  button.classList.add("selected");
  document.getElementById("observationStatus").textContent =
    "Selected: " + selectedObservation;
}

function showStep(stepNumber) {
  for (let i = 1; i <= 4; i++) {
    document.getElementById("step" + i).classList.toggle("hidden", i !== stepNumber);
  }
}

function showChecklist() {
  if (!selectedObservation) {
    document.getElementById("observationStatus").textContent =
      "Please select an observation before continuing.";
    return;
  }
  showStep(2);
}

function showTip() {
  document.getElementById("selectedObservation").textContent = selectedObservation;
  document.getElementById("guidanceText").textContent = guidance[selectedObservation];
  showStep(3);
}

function finish() { showStep(4); }

function restart() {
  selectedObservation = "";
  document.querySelectorAll(".choice").forEach(item => item.classList.remove("selected"));
  document.querySelectorAll(".checklist input").forEach(item => item.checked = false);
  document.getElementById("observationStatus").textContent = "No observation selected yet.";
  showStep(1);
}
