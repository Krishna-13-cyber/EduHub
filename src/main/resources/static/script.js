const tabs = document.querySelectorAll('.tab');
const panels = document.querySelectorAll('.panel');

for (const tab of tabs) {
  tab.addEventListener('click', () => {
    tabs.forEach((t) => t.classList.remove('active'));
    panels.forEach((p) => p.classList.remove('active'));
    tab.classList.add('active');
    document.getElementById(tab.dataset.target).classList.add('active');
  });
}

async function loadCompany() {
  const response = await fetch('/api/company');
  const company = await response.json();
  document.getElementById('company-name').textContent = company.name;
  document.getElementById('company-anthem').textContent = `“${company.anthem}”`;
  document.getElementById('company-mission').textContent = company.mission;
  const segments = document.getElementById('segments');
  segments.innerHTML = '';
  [...company.segments, `Subjects: ${company.subjects.join(' / ')}`].forEach((item) => {
    const pill = document.createElement('span');
    pill.textContent = item;
    segments.appendChild(pill);
  });
}

function renderCourseCard(course) {
  const rows = course.plans
    .map((plan) => `<tr><td>${plan.name}</td><td>${plan.duration}</td><td>${plan.feeInr}</td></tr>`)
    .join('');
  const outcomes = course.outcomes.map((x) => `<li>${x}</li>`).join('');

  return `<article class="course-card">
    <h3>${course.title} (${course.segment})</h3>
    <p>${course.category}</p>
    <table>
      <thead><tr><th>Plan</th><th>Timeline</th><th>Fee</th></tr></thead>
      <tbody>${rows}</tbody>
    </table>
    <ul>${outcomes}</ul>
  </article>`;
}

async function loadCourses() {
  const response = await fetch('/api/courses');
  const courses = await response.json();
  document.getElementById('course-grid').innerHTML = courses.map(renderCourseCard).join('');
}

async function setupInquiryForm() {
  const form = document.getElementById('inquiry-form');
  const status = document.getElementById('inquiry-status');
  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const formData = new FormData(form);
    const payload = Object.fromEntries(formData.entries());

    const response = await fetch('/api/inquiries', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    if (response.ok) {
      const result = await response.json();
      status.textContent = `Inquiry received. Ticket: ${result.ticket}`;
      form.reset();
    } else {
      status.textContent = 'Unable to submit inquiry right now. Please try again.';
    }
  });
}

loadCompany();
loadCourses();
setupInquiryForm();
