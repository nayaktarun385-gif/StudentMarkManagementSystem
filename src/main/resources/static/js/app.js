/**
 * APEX UNIVERSITY ERP - INTERACTIVE APPLICATION CONTROLLER
 * Single Page Architecture with RESTful AJAX Integration
 */

// Global State
const state = {
    currentSection: 'dashboard',
    departments: [],
    teachers: [],
    subjects: [],
    examinations: [],
    students: [],
    studentPagination: {
        page: 0,
        size: 10,
        totalPages: 1,
        totalElements: 0
    },
    charts: {
        performanceLine: null,
        subjectBar: null,
        passFailDoughnut: null
    }
};

// Document Ready
document.addEventListener('DOMContentLoaded', () => {
    initNavigation();
    initSidebarToggle();
    loadDepartments();
    loadExaminations();
    loadDashboard();
    setupMarksAutoCalculation();
    setupStudentUsnLiveValidation();
});

/* ===================================================================
   NAVIGATION & VIEW ROUTING
   =================================================================== */
function initNavigation() {
    const navLinks = document.querySelectorAll('.nav-item-link[data-section]');
    navLinks.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();
            const section = link.getAttribute('data-section');
            navigateTo(section);
        });
    });
}

function navigateTo(section) {
    state.currentSection = section;

    // Update active state in sidebar
    document.querySelectorAll('.nav-item-link').forEach(link => {
        link.classList.toggle('active', link.getAttribute('data-section') === section);
    });

    // Update Topbar Title
    const titleMap = {
        'dashboard': 'Executive Overview',
        'students': 'Student Information System',
        'teachers': 'Faculty & Staff Management',
        'departments': 'Academic Departments',
        'subjects': 'Curriculum & Courses',
        'examinations': 'Examinations & Schedules',
        'marks': 'Examination Marks & Assessment',
        'results': 'Digital Marksheet & Results',
        'inspector': 'Auto-Increment ID Verification',
        'settings': 'System Settings'
    };
    const titleElem = document.getElementById('pageTitle');
    if (titleElem) titleElem.textContent = titleMap[section] || 'Management Portal';

    // Show selected section container
    document.querySelectorAll('.erp-section').forEach(sec => {
        sec.classList.add('d-none');
    });
    const target = document.getElementById(`section-${section}`);
    if (target) {
        target.classList.remove('d-none');
        target.classList.add('fade-in-section');
    }

    // Trigger section-specific data loading
    switch(section) {
        case 'dashboard':
            loadDashboard();
            break;
        case 'students':
            loadStudents();
            break;
        case 'teachers':
            loadTeachers();
            break;
        case 'departments':
            renderDepartments();
            break;
        case 'subjects':
            loadSubjects();
            break;
        case 'examinations':
            renderExaminationsTable();
            break;
        case 'marks':
            loadMarks();
            break;
        case 'results':
            initResultsView();
            break;
        case 'inspector':
            loadAutoIncrementInspection();
            break;
    }
}

function initSidebarToggle() {
    const toggleBtn = document.getElementById('sidebarToggle');
    const sidebar = document.getElementById('appSidebar');
    const mainWrapper = document.getElementById('mainWrapper');

    if (toggleBtn && sidebar && mainWrapper) {
        toggleBtn.addEventListener('click', () => {
            sidebar.classList.toggle('collapsed');
            mainWrapper.classList.toggle('expanded');
        });
    }
}

/* ===================================================================
   DASHBOARD CONTROLLER & CHART.JS
   =================================================================== */
async function loadDashboard() {
    try {
        const res = await fetch('/api/dashboard/stats');
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        const data = json.data;

        // Animate Statistic Counters
        animateValue('statStudents', 0, data.totalStudents, 800);
        animateValue('statTeachers', 0, data.totalTeachers, 800);
        animateValue('statSubjects', 0, data.totalSubjects, 800);
        animateValue('statExaminations', 0, data.totalExaminations, 800);
        animateValue('statAvgMarks', 0, data.averageMarks, 800, ' %');
        animateValue('statPassRate', 0, data.passPercentage, 800, ' %');
        animateValue('statFailRate', 0, data.failPercentage, 800, ' %');

        // Render Charts
        renderPerformanceLineChart(data.performanceLineChart);
        renderSubjectBarChart(data.subjectMarksBarChart);
        renderPassFailDoughnutChart(data.passFailDoughnutChart);

        // Render Recent Tables
        renderRecentStudents(data.recentStudents);
        renderRecentResults(data.recentResults);

    } catch (err) {
        console.error('Error loading dashboard:', err);
        showToast('Error loading dashboard stats: ' + err.message, 'error');
    }
}

function animateValue(id, start, end, duration, suffix = '') {
    const obj = document.getElementById(id);
    if (!obj) return;
    let startTimestamp = null;
    const step = (timestamp) => {
        if (!startTimestamp) startTimestamp = timestamp;
        const progress = Math.min((timestamp - startTimestamp) / duration, 1);
        const current = Math.floor(progress * (end - start) + start);
        obj.textContent = current + suffix;
        if (progress < 1) {
            window.requestAnimationFrame(step);
        } else {
            obj.textContent = end + suffix;
        }
    };
    window.requestAnimationFrame(step);
}

function renderPerformanceLineChart(chartData) {
    const ctx = document.getElementById('chartPerformanceLine');
    if (!ctx) return;
    if (state.charts.performanceLine) state.charts.performanceLine.destroy();

    state.charts.performanceLine = new Chart(ctx, {
        type: 'line',
        data: {
            labels: chartData?.labels || ['Sem 1', 'Sem 2', 'Sem 3', 'Sem 4', 'Sem 5', 'Sem 6', 'Sem 7', 'Sem 8'],
            datasets: [
                {
                    label: 'Semester Average (%)',
                    data: [72.5, 74.0, 78.2, 76.8, 81.5, 83.2, 85.0, 88.4],
                    borderColor: '#2563EB',
                    backgroundColor: 'rgba(37, 99, 235, 0.08)',
                    fill: true,
                    tension: 0.4,
                    borderWidth: 3,
                    pointBackgroundColor: '#2563EB',
                    pointRadius: 4,
                    pointHoverRadius: 6
                },
                {
                    label: 'Passing Benchmark (40%)',
                    data: [40, 40, 40, 40, 40, 40, 40, 40],
                    borderColor: '#EF4444',
                    borderDash: [5, 5],
                    borderWidth: 2,
                    fill: false,
                    pointRadius: 0
                }
            ]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { position: 'top', labels: { font: { family: 'Plus Jakarta Sans', weight: '600' } } }
            },
            scales: {
                y: { min: 0, max: 100, grid: { color: '#F1F5F9' } },
                x: { grid: { display: false } }
            }
        }
    });
}

function renderSubjectBarChart(chartData) {
    const ctx = document.getElementById('chartSubjectBar');
    if (!ctx) return;
    if (state.charts.subjectBar) state.charts.subjectBar.destroy();

    state.charts.subjectBar = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: chartData?.labels || ['CS501', 'CS502', 'CS503', 'CS504', 'CS505', 'EC301'],
            datasets: [{
                label: 'Average Score',
                data: chartData?.data || [78.5, 82.0, 69.5, 88.0, 74.2, 81.0],
                backgroundColor: [
                    'rgba(37, 99, 235, 0.85)',
                    'rgba(124, 58, 237, 0.85)',
                    'rgba(6, 182, 212, 0.85)',
                    'rgba(16, 185, 129, 0.85)',
                    'rgba(245, 158, 11, 0.85)',
                    'rgba(37, 99, 235, 0.7)'
                ],
                borderRadius: 8,
                borderSkipped: false
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: {
                y: { min: 0, max: 100, grid: { color: '#F1F5F9' } },
                x: { grid: { display: false } }
            }
        }
    });
}

function renderPassFailDoughnutChart(chartData) {
    const ctx = document.getElementById('chartPassFail');
    if (!ctx) return;
    if (state.charts.passFailDoughnut) state.charts.passFailDoughnut.destroy();

    state.charts.passFailDoughnut = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: chartData?.labels || ['Passed', 'Failed', 'Distinction (>=80%)'],
            datasets: [{
                data: chartData?.data || [65, 10, 25],
                backgroundColor: ['#10B981', '#EF4444', '#7C3AED'],
                borderWidth: 2,
                borderColor: '#FFFFFF'
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            cutout: '70%',
            plugins: {
                legend: { position: 'bottom', labels: { boxWidth: 12, font: { family: 'Plus Jakarta Sans', weight: '600' } } }
            }
        }
    });
}

function renderRecentStudents(students) {
    const tbody = document.getElementById('recentStudentsBody');
    if (!tbody) return;
    if (!students || students.length === 0) {
        tbody.innerHTML = '<tr><td colspan="4" class="text-center text-muted py-3">No registrations found</td></tr>';
        return;
    }
    tbody.innerHTML = students.map(s => `
        <tr>
            <td><span class="pk-badge">#${s.id}</span></td>
            <td>
                <div class="fw-bold">${escapeHtml(s.fullName)}</div>
                <small class="text-muted">${escapeHtml(s.usn)}</small>
            </td>
            <td><span class="badge bg-light text-dark">${escapeHtml(s.department?.departmentCode || 'N/A')}</span></td>
            <td><span class="status-pill active">Sem ${s.semester}</span></td>
        </tr>
    `).join('');
}

function renderRecentResults(results) {
    const tbody = document.getElementById('recentResultsBody');
    if (!tbody) return;
    if (!results || results.length === 0) {
        tbody.innerHTML = '<tr><td colspan="4" class="text-center text-muted py-3">No exam results recorded</td></tr>';
        return;
    }
    tbody.innerHTML = results.map(r => `
        <tr>
            <td><span class="pk-badge">#${r.id}</span></td>
            <td>
                <div class="fw-bold">${escapeHtml(r.student?.fullName || 'N/A')}</div>
                <small class="text-muted">${escapeHtml(r.student?.usn || '')}</small>
            </td>
            <td><span class="fw-bold text-primary">${r.overallPercentage}%</span> (SGPA: ${r.sgpa})</td>
            <td><span class="status-pill ${r.resultStatus?.toLowerCase() === 'pass' ? 'pass' : 'fail'}">${r.resultStatus}</span></td>
        </tr>
    `).join('');
}

/* ===================================================================
   STUDENT MANAGEMENT MODULE (CRUD + LIVE FILTER + PAGINATION)
   =================================================================== */
async function loadStudents(page = 0) {
    try {
        state.studentPagination.page = page;
        const deptId = document.getElementById('filterStudentDept')?.value || '';
        const semester = document.getElementById('filterStudentSemester')?.value || '';
        const keyword = document.getElementById('searchStudentInput')?.value || '';

        let url = `/api/students?page=${page}&size=${state.studentPagination.size}`;
        if (deptId) url += `&deptId=${deptId}`;
        if (semester) url += `&semester=${semester}`;
        if (keyword) url += `&keyword=${encodeURIComponent(keyword)}`;

        const res = await fetch(url);
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        const pageData = json.data;
        state.students = pageData.content;
        state.studentPagination.totalPages = pageData.totalPages;
        state.studentPagination.totalElements = pageData.totalElements;

        renderStudentTable(pageData.content);
        renderStudentPagination(pageData);
        updateStudentCounters(pageData.totalElements);

    } catch (err) {
        console.error('Error loading students:', err);
        showToast('Failed to load students: ' + err.message, 'error');
    }
}

function renderStudentTable(students) {
    const tbody = document.getElementById('studentTableBody');
    if (!tbody) return;

    if (!students || students.length === 0) {
        tbody.innerHTML = `<tr><td colspan="9" class="text-center text-muted py-4">
            <i class="bi bi-inbox fs-2 d-block mb-2"></i>No student records found. Click 'Add Student' to create one.</td></tr>`;
        return;
    }

    tbody.innerHTML = students.map(s => `
        <tr>
            <td><span class="pk-badge">#${s.id}</span></td>
            <td><span class="usn-badge">${escapeHtml(s.usn)}</span></td>
            <td>
                <div class="d-flex align-items-center gap-2">
                    <div class="user-avatar" style="width: 32px; height: 32px; font-size: 0.75rem;">
                        ${getInitials(s.fullName)}
                    </div>
                    <div>
                        <div class="fw-bold">${escapeHtml(s.fullName)}</div>
                        <small class="text-muted">${escapeHtml(s.email)}</small>
                    </div>
                </div>
            </td>
            <td><span class="badge bg-primary bg-opacity-10 text-primary fw-bold">${escapeHtml(s.department?.departmentCode || 'N/A')}</span></td>
            <td><span class="fw-bold">Sem ${s.semester}</span></td>
            <td><small>${escapeHtml(s.academicYear)}</small></td>
            <td><small class="text-muted">${escapeHtml(s.phone)}</small></td>
            <td><span class="status-pill active">${s.status || 'ACTIVE'}</span></td>
            <td>
                <div class="d-flex gap-1">
                    <button class="btn-icon-action" title="View Profile" onclick="viewStudentProfile(${s.id})">
                        <i class="bi bi-person-badge"></i>
                    </button>
                    <button class="btn-icon-action" title="Edit Student" onclick="openEditStudentModal(${s.id})">
                        <i class="bi bi-pencil-square"></i>
                    </button>
                    <button class="btn-icon-action delete" title="Delete Student" onclick="confirmDeleteStudent(${s.id}, '${escapeHtml(s.fullName)}')">
                        <i class="bi bi-trash3"></i>
                    </button>
                </div>
            </td>
        </tr>
    `).join('');
}

function renderStudentPagination(pageData) {
    const container = document.getElementById('studentPagination');
    if (!container) return;

    const current = pageData.number;
    const total = pageData.totalPages;

    if (total <= 1) {
        container.innerHTML = '';
        return;
    }

    let html = `<li class="page-item ${current === 0 ? 'disabled' : ''}">
        <a class="page-link" href="#" onclick="loadStudents(${current - 1}); return false;">Previous</a>
    </li>`;

    for (let i = 0; i < total; i++) {
        html += `<li class="page-item ${current === i ? 'active' : ''}">
            <a class="page-link" href="#" onclick="loadStudents(${i}); return false;">${i + 1}</a>
        </li>`;
    }

    html += `<li class="page-item ${current === total - 1 ? 'disabled' : ''}">
        <a class="page-link" href="#" onclick="loadStudents(${current + 1}); return false;">Next</a>
    </li>`;

    container.innerHTML = html;
}

function updateStudentCounters(count) {
    const badge = document.getElementById('studentTotalBadge');
    if (badge) badge.textContent = `${count} Students Registered`;
}

// Open Add Student Modal
function openAddStudentModal() {
    const form = document.getElementById('studentForm');
    if (form) form.reset();

    document.getElementById('studentModalTitle').textContent = 'Register New Student';
    document.getElementById('studentModalIdDisplay').value = 'Auto-Generated by Database (Read-Only)';
    document.getElementById('studentEditId').value = '';

    // Clear validation styling
    const usnInput = document.getElementById('studentUsn');
    usnInput.classList.remove('is-valid', 'is-invalid');
    document.getElementById('usnFeedback').textContent = '';

    populateDepartmentSelect('studentDepartment');

    const modal = new bootstrap.Modal(document.getElementById('studentModal'));
    modal.show();
}

// Open Edit Student Modal
async function openEditStudentModal(id) {
    try {
        const res = await fetch(`/api/students/${id}`);
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        const s = json.data;
        document.getElementById('studentModalTitle').textContent = `Edit Student #${s.id}`;
        document.getElementById('studentModalIdDisplay').value = `#${s.id} (Permanent Primary Key)`;
        document.getElementById('studentEditId').value = s.id;

        document.getElementById('studentUsn').value = s.usn;
        document.getElementById('studentFullName').value = s.fullName;
        document.getElementById('studentEmail').value = s.email;
        document.getElementById('studentPhone').value = s.phone;
        document.getElementById('studentSemester').value = s.semester;
        document.getElementById('studentAcademicYear').value = s.academicYear;
        document.getElementById('studentGender').value = s.gender || 'Other';
        document.getElementById('studentAddress').value = s.address || '';
        document.getElementById('studentStatus').value = s.status || 'ACTIVE';

        await populateDepartmentSelect('studentDepartment');
        if (s.department) {
            document.getElementById('studentDepartment').value = s.department.id;
        }

        const modal = new bootstrap.Modal(document.getElementById('studentModal'));
        modal.show();
    } catch (err) {
        showToast('Error fetching student details: ' + err.message, 'error');
    }
}

// Save or Update Student
async function saveStudentSubmit() {
    const form = document.getElementById('studentForm');
    if (!form.checkValidity()) {
        form.reportValidity();
        return;
    }

    const editId = document.getElementById('studentEditId').value;
    const isEdit = Boolean(editId);

    const payload = {
        usn: document.getElementById('studentUsn').value.trim().toUpperCase(),
        fullName: document.getElementById('studentFullName').value.trim(),
        email: document.getElementById('studentEmail').value.trim(),
        phone: document.getElementById('studentPhone').value.trim(),
        department: { id: parseInt(document.getElementById('studentDepartment').value) },
        semester: parseInt(document.getElementById('studentSemester').value),
        academicYear: document.getElementById('studentAcademicYear').value.trim(),
        gender: document.getElementById('studentGender').value,
        address: document.getElementById('studentAddress').value.trim(),
        status: document.getElementById('studentStatus').value
    };

    try {
        const url = isEdit ? `/api/students/${editId}` : '/api/students';
        const method = isEdit ? 'PUT' : 'POST';

        const res = await fetch(url, {
            method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('studentModal')).hide();
        showToast(json.message, 'success');
        loadStudents(state.studentPagination.page);
        loadDashboard(); // Refresh KPI cards

    } catch (err) {
        showToast('Save failed: ' + err.message, 'error');
    }
}

// Delete Student
function confirmDeleteStudent(id, name) {
    if (confirm(`Are you sure you want to delete Student #${id} - ${name}?\n\nNotice: In accordance with database AUTO_INCREMENT principles, deleted primary key #${id} will NEVER be reused for future students.`)) {
        deleteStudent(id);
    }
}

async function deleteStudent(id) {
    try {
        const res = await fetch(`/api/students/${id}`, { method: 'DELETE' });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        showToast(json.message, 'warning');
        loadStudents(state.studentPagination.page);
        loadDashboard();
    } catch (err) {
        showToast('Delete error: ' + err.message, 'error');
    }
}

// View Student Profile ID Card Modal
async function viewStudentProfile(id) {
    try {
        const res = await fetch(`/api/students/${id}`);
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        const s = json.data;
        document.getElementById('profileIdBadge').textContent = `#${s.id}`;
        document.getElementById('profileName').textContent = s.fullName;
        document.getElementById('profileUsn').textContent = s.usn;
        document.getElementById('profileDept').textContent = s.department?.name || 'N/A';
        document.getElementById('profileSem').textContent = `Semester ${s.semester}`;
        document.getElementById('profileYear').textContent = s.academicYear;
        document.getElementById('profileEmail').textContent = s.email;
        document.getElementById('profilePhone').textContent = s.phone;
        document.getElementById('profileAddress').textContent = s.address || 'Not specified';
        document.getElementById('profileAvatar').textContent = getInitials(s.fullName);

        const modal = new bootstrap.Modal(document.getElementById('studentProfileModal'));
        modal.show();
    } catch (err) {
        showToast('Failed to load profile: ' + err.message, 'error');
    }
}

// Live USN Validation
function setupStudentUsnLiveValidation() {
    const usnInput = document.getElementById('studentUsn');
    if (!usnInput) return;

    let timeout = null;
    usnInput.addEventListener('input', () => {
        clearTimeout(timeout);
        const usn = usnInput.value.trim().toUpperCase();
        const editId = document.getElementById('studentEditId').value;
        const feedback = document.getElementById('usnFeedback');

        if (usn.length < 5) {
            usnInput.classList.remove('is-valid', 'is-invalid');
            feedback.textContent = '';
            return;
        }

        timeout = setTimeout(async () => {
            try {
                let url = `/api/students/check-usn?usn=${encodeURIComponent(usn)}`;
                if (editId) url += `&excludeId=${editId}`;

                const res = await fetch(url);
                const json = await res.json();
                if (json.data.available) {
                    usnInput.classList.remove('is-invalid');
                    usnInput.classList.add('is-valid');
                    feedback.className = 'valid-feedback';
                    feedback.textContent = `USN '${usn}' is available!`;
                } else {
                    usnInput.classList.remove('is-valid');
                    usnInput.classList.add('is-invalid');
                    feedback.className = 'invalid-feedback';
                    feedback.textContent = `USN '${usn}' already exists in database!`;
                }
            } catch (e) {}
        }, 300);
    });
}

/* ===================================================================
   FACULTY / TEACHER MANAGEMENT
   =================================================================== */
async function loadTeachers() {
    try {
        const res = await fetch('/api/teachers');
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        state.teachers = json.data;
        renderTeacherTable(json.data);
    } catch (err) {
        showToast('Error loading teachers: ' + err.message, 'error');
    }
}

function renderTeacherTable(teachers) {
    const tbody = document.getElementById('teacherTableBody');
    if (!tbody) return;

    if (!teachers || teachers.length === 0) {
        tbody.innerHTML = '<tr><td colspan="7" class="text-center text-muted py-4">No teachers found</td></tr>';
        return;
    }

    tbody.innerHTML = teachers.map(t => `
        <tr>
            <td><span class="pk-badge">#${t.id}</span></td>
            <td><span class="usn-badge">${escapeHtml(t.employeeCode)}</span></td>
            <td>
                <div class="fw-bold">${escapeHtml(t.fullName)}</div>
                <small class="text-muted">${escapeHtml(t.qualification || '')}</small>
            </td>
            <td><span class="badge bg-light text-dark">${escapeHtml(t.designation)}</span></td>
            <td><span class="badge bg-primary bg-opacity-10 text-primary">${escapeHtml(t.department?.departmentCode || 'N/A')}</span></td>
            <td><small>${escapeHtml(t.email)}<br>${escapeHtml(t.phone)}</small></td>
            <td>
                <button class="btn-icon-action delete" title="Delete" onclick="deleteTeacher(${t.id})">
                    <i class="bi bi-trash3"></i>
                </button>
            </td>
        </tr>
    `).join('');
}

function openAddTeacherModal() {
    const form = document.getElementById('teacherForm');
    if (form) form.reset();
    populateDepartmentSelect('teacherDepartment');
    const modal = new bootstrap.Modal(document.getElementById('teacherModal'));
    modal.show();
}

async function saveTeacherSubmit() {
    const form = document.getElementById('teacherForm');
    if (!form.checkValidity()) { form.reportValidity(); return; }

    const payload = {
        employeeCode: document.getElementById('teacherCode').value.trim().toUpperCase(),
        fullName: document.getElementById('teacherName').value.trim(),
        email: document.getElementById('teacherEmail').value.trim(),
        phone: document.getElementById('teacherPhone').value.trim(),
        designation: document.getElementById('teacherDesignation').value.trim(),
        department: { id: parseInt(document.getElementById('teacherDepartment').value) },
        qualification: document.getElementById('teacherQualification').value.trim(),
        experienceYears: parseInt(document.getElementById('teacherExp').value || 0),
        status: 'ACTIVE'
    };

    try {
        const res = await fetch('/api/teachers', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('teacherModal')).hide();
        showToast(json.message, 'success');
        loadTeachers();
        loadDashboard();
    } catch (err) {
        showToast('Failed to save teacher: ' + err.message, 'error');
    }
}

async function deleteTeacher(id) {
    if (!confirm(`Delete Teacher #${id}? ID will not be reused.`)) return;
    try {
        const res = await fetch(`/api/teachers/${id}`, { method: 'DELETE' });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        showToast(json.message, 'warning');
        loadTeachers();
        loadDashboard();
    } catch (err) {
        showToast('Error: ' + err.message, 'error');
    }
}

/* ===================================================================
   DEPARTMENTS MODULE
   =================================================================== */
async function loadDepartments() {
    try {
        const res = await fetch('/api/departments');
        const json = await res.json();
        if (json.success) {
            state.departments = json.data;
            populateDepartmentSelect('filterStudentDept', true);
            populateDepartmentSelect('studentDepartment');
            populateDepartmentSelect('teacherDepartment');
            populateDepartmentSelect('subjectDepartment');
        }
    } catch (e) {}
}

function renderDepartments() {
    const container = document.getElementById('departmentsGrid');
    if (!container) return;

    if (state.departments.length === 0) {
        container.innerHTML = '<div class="col-12 text-center text-muted py-4">No departments found</div>';
        return;
    }

    container.innerHTML = state.departments.map(d => `
        <div class="col-md-4 mb-4">
            <div class="erp-card hover-lift h-100">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <span class="pk-badge">Dept ID: #${d.id}</span>
                    <span class="badge bg-primary fs-6 px-3 py-1">${escapeHtml(d.departmentCode)}</span>
                </div>
                <h4 class="fw-bold mb-2">${escapeHtml(d.name)}</h4>
                <div class="text-muted small mb-3">
                    <div><i class="bi bi-person-fill me-1"></i><strong>HOD:</strong> ${escapeHtml(d.hodName || 'N/A')}</div>
                    <div><i class="bi bi-geo-alt-fill me-1"></i>${escapeHtml(d.building || 'Main Campus')}</div>
                    <div><i class="bi bi-envelope-fill me-1"></i>${escapeHtml(d.email || 'N/A')}</div>
                </div>
                <div class="d-flex justify-content-between align-items-center pt-2 border-top">
                    <small class="text-muted">Auto-Increment ID Generated</small>
                    <button class="btn btn-sm btn-outline-danger" onclick="deleteDepartment(${d.id})">Delete</button>
                </div>
            </div>
        </div>
    `).join('');
}

function openAddDepartmentModal() {
    document.getElementById('departmentForm').reset();
    const modal = new bootstrap.Modal(document.getElementById('departmentModal'));
    modal.show();
}

async function saveDepartmentSubmit() {
    const payload = {
        departmentCode: document.getElementById('deptCode').value.trim().toUpperCase(),
        name: document.getElementById('deptName').value.trim(),
        hodName: document.getElementById('deptHod').value.trim(),
        email: document.getElementById('deptEmail').value.trim(),
        phone: document.getElementById('deptPhone').value.trim(),
        building: document.getElementById('deptBuilding').value.trim()
    };

    try {
        const res = await fetch('/api/departments', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('departmentModal')).hide();
        showToast(json.message, 'success');
        await loadDepartments();
        renderDepartments();
        loadDashboard();
    } catch (err) {
        showToast('Error saving department: ' + err.message, 'error');
    }
}

async function deleteDepartment(id) {
    if (!confirm(`Delete Department #${id}?`)) return;
    try {
        const res = await fetch(`/api/departments/${id}`, { method: 'DELETE' });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        showToast(json.message, 'warning');
        await loadDepartments();
        renderDepartments();
        loadDashboard();
    } catch (err) {
        showToast('Cannot delete department: ' + err.message, 'error');
    }
}

/* ===================================================================
   CURRICULUM & SUBJECTS MODULE
   =================================================================== */
async function loadSubjects() {
    try {
        const res = await fetch('/api/subjects');
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        state.subjects = json.data;
        renderSubjectsTable(json.data);
    } catch (err) {
        showToast('Error loading subjects: ' + err.message, 'error');
    }
}

function renderSubjectsTable(subjects) {
    const tbody = document.getElementById('subjectsTableBody');
    if (!tbody) return;

    if (!subjects || subjects.length === 0) {
        tbody.innerHTML = '<tr><td colspan="8" class="text-center text-muted py-4">No subjects registered</td></tr>';
        return;
    }

    tbody.innerHTML = subjects.map(s => `
        <tr>
            <td><span class="pk-badge">#${s.id}</span></td>
            <td><span class="usn-badge">${escapeHtml(s.subjectCode)}</span></td>
            <td><div class="fw-bold">${escapeHtml(s.subjectName)}</div></td>
            <td><span class="badge bg-light text-dark">${escapeHtml(s.department?.departmentCode || 'N/A')}</span></td>
            <td>Sem ${s.semester}</td>
            <td>${s.credits} Credits</td>
            <td><small>Int: ${s.maxInternalMarks} / Ext: ${s.maxExternalMarks} (Pass: ${s.passingMarks})</small></td>
            <td>
                <button class="btn-icon-action delete" title="Delete" onclick="deleteSubject(${s.id})">
                    <i class="bi bi-trash3"></i>
                </button>
            </td>
        </tr>
    `).join('');
}

function openAddSubjectModal() {
    document.getElementById('subjectForm').reset();
    populateDepartmentSelect('subjectDepartment');
    const modal = new bootstrap.Modal(document.getElementById('subjectModal'));
    modal.show();
}

async function saveSubjectSubmit() {
    const payload = {
        subjectCode: document.getElementById('subCode').value.trim().toUpperCase(),
        subjectName: document.getElementById('subName').value.trim(),
        department: { id: parseInt(document.getElementById('subjectDepartment').value) },
        semester: parseInt(document.getElementById('subSemester').value),
        credits: parseInt(document.getElementById('subCredits').value),
        maxInternalMarks: parseInt(document.getElementById('subMaxInternal').value),
        maxExternalMarks: parseInt(document.getElementById('subMaxExternal').value),
        passingMarks: parseInt(document.getElementById('subPassMarks').value)
    };

    try {
        const res = await fetch('/api/subjects', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('subjectModal')).hide();
        showToast(json.message, 'success');
        loadSubjects();
        loadDashboard();
    } catch (err) {
        showToast('Error saving subject: ' + err.message, 'error');
    }
}

async function deleteSubject(id) {
    if (!confirm(`Delete Subject #${id}?`)) return;
    try {
        const res = await fetch(`/api/subjects/${id}`, { method: 'DELETE' });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        showToast(json.message, 'warning');
        loadSubjects();
        loadDashboard();
    } catch (err) {
        showToast('Error: ' + err.message, 'error');
    }
}

/* ===================================================================
   EXAMINATIONS MODULE
   =================================================================== */
async function loadExaminations() {
    try {
        const res = await fetch('/api/examinations');
        const json = await res.json();
        if (json.success) {
            state.examinations = json.data;
            populateExamSelects();
        }
    } catch (e) {}
}

function renderExaminationsTable() {
    const tbody = document.getElementById('examinationsTableBody');
    if (!tbody) return;

    if (state.examinations.length === 0) {
        tbody.innerHTML = '<tr><td colspan="7" class="text-center text-muted py-4">No examinations scheduled</td></tr>';
        return;
    }

    tbody.innerHTML = state.examinations.map(e => `
        <tr>
            <td><span class="pk-badge">#${e.id}</span></td>
            <td><span class="usn-badge">${escapeHtml(e.examCode)}</span></td>
            <td><div class="fw-bold">${escapeHtml(e.examName)}</div></td>
            <td>Sem ${e.semester} (${escapeHtml(e.academicYear)})</td>
            <td><small>${e.startDate} to ${e.endDate}</small></td>
            <td><span class="status-pill active">${e.status}</span></td>
            <td>
                <button class="btn-icon-action delete" title="Delete" onclick="deleteExamination(${e.id})">
                    <i class="bi bi-trash3"></i>
                </button>
            </td>
        </tr>
    `).join('');
}

function openAddExamModal() {
    document.getElementById('examForm').reset();
    const modal = new bootstrap.Modal(document.getElementById('examModal'));
    modal.show();
}

async function saveExamSubmit() {
    const payload = {
        examCode: document.getElementById('examCodeInput').value.trim().toUpperCase(),
        examName: document.getElementById('examNameInput').value.trim(),
        academicYear: document.getElementById('examYearInput').value.trim(),
        semester: parseInt(document.getElementById('examSemInput').value),
        startDate: document.getElementById('examStartDate').value,
        endDate: document.getElementById('examEndDate').value,
        status: document.getElementById('examStatus').value
    };

    try {
        const res = await fetch('/api/examinations', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('examModal')).hide();
        showToast(json.message, 'success');
        await loadExaminations();
        renderExaminationsTable();
        loadDashboard();
    } catch (err) {
        showToast('Error saving exam: ' + err.message, 'error');
    }
}

async function deleteExamination(id) {
    if (!confirm(`Delete Examination #${id}?`)) return;
    try {
        const res = await fetch(`/api/examinations/${id}`, { method: 'DELETE' });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);
        showToast(json.message, 'warning');
        await loadExaminations();
        renderExaminationsTable();
        loadDashboard();
    } catch (err) {
        showToast('Error: ' + err.message, 'error');
    }
}

/* ===================================================================
   MARKS MANAGEMENT MODULE (AUTO-CALCULATION & ENTRY)
   =================================================================== */
async function loadMarks() {
    try {
        const examId = document.getElementById('filterMarksExam')?.value || '';
        let url = '/api/marks';
        if (examId) url += `?examId=${examId}`;

        const res = await fetch(url);
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        renderMarksTable(json.data);
    } catch (err) {
        showToast('Error loading marks: ' + err.message, 'error');
    }
}

function renderMarksTable(marksList) {
    const tbody = document.getElementById('marksTableBody');
    if (!tbody) return;

    if (!marksList || marksList.length === 0) {
        tbody.innerHTML = '<tr><td colspan="10" class="text-center text-muted py-4">No marks entered for this selection</td></tr>';
        return;
    }

    tbody.innerHTML = marksList.map(m => `
        <tr>
            <td><span class="pk-badge">#${m.id}</span></td>
            <td>
                <div class="fw-bold">${escapeHtml(m.student?.fullName || 'N/A')}</div>
                <small class="text-muted">Student ID: #${m.student?.id}</small>
            </td>
            <td><span class="usn-badge">${escapeHtml(m.student?.usn || '')}</span></td>
            <td>
                <div class="fw-bold">${escapeHtml(m.subject?.subjectCode || '')}</div>
                <small class="text-muted">${escapeHtml(m.subject?.subjectName || '')}</small>
            </td>
            <td><strong>${m.internalMarks}</strong> / ${m.subject?.maxInternalMarks || 40}</td>
            <td><strong>${m.externalMarks}</strong> / ${m.subject?.maxExternalMarks || 60}</td>
            <td><span class="fw-bold text-primary fs-6">${m.totalMarks}</span></td>
            <td><strong>${m.percentage}%</strong></td>
            <td><span class="grade-badge ${getGradeClass(m.grade)}">${m.grade}</span></td>
            <td>
                <span class="status-pill ${m.status?.toLowerCase() === 'pass' ? 'pass' : (m.status?.toLowerCase() === 'fail' ? 'fail' : 'pending')}">
                    ${m.status}
                </span>
            </td>
        </tr>
    `).join('');
}

function openAddMarksModal() {
    document.getElementById('marksForm').reset();
    document.getElementById('marksModalIdDisplay').value = 'Auto-Generated by Database';
    document.getElementById('marksCalcTotal').textContent = '0.0';
    document.getElementById('marksCalcPercentage').textContent = '0.0%';
    document.getElementById('marksCalcGrade').textContent = '-';
    document.getElementById('marksCalcStatus').textContent = 'PENDING';
    document.getElementById('marksCalcStatus').className = 'status-pill pending';

    populateStudentSelect('marksStudentSelect');
    populateSubjectSelect('marksSubjectSelect');
    populateExamSelects();

    const modal = new bootstrap.Modal(document.getElementById('marksModal'));
    modal.show();
}

function setupMarksAutoCalculation() {
    const intInput = document.getElementById('marksInternal');
    const extInput = document.getElementById('marksExternal');
    const subSelect = document.getElementById('marksSubjectSelect');

    const recalculate = () => {
        const internal = parseFloat(intInput?.value || 0);
        const external = parseFloat(extInput?.value || 0);
        const total = Math.round((internal + external) * 10) / 10;

        let maxTotal = 100;
        const selectedSubjectId = subSelect?.value;
        const sub = state.subjects.find(s => s.id == selectedSubjectId);
        if (sub) {
            maxTotal = (sub.maxInternalMarks || 40) + (sub.maxExternalMarks || 60);
        }

        const percentage = maxTotal > 0 ? Math.round(((total / maxTotal) * 100) * 10) / 10 : 0;

        let status = 'PENDING';
        let grade = 'F';
        const passMarks = sub?.passingMarks || 40;

        if (total >= passMarks) {
            status = 'PASS';
            if (percentage >= 90) grade = 'A+';
            else if (percentage >= 80) grade = 'A';
            else if (percentage >= 70) grade = 'B+';
            else if (percentage >= 60) grade = 'B';
            else if (percentage >= 50) grade = 'C';
            else grade = 'P';
        } else {
            status = 'FAIL';
            grade = 'F';
        }

        const totalEl = document.getElementById('marksCalcTotal');
        const pctEl = document.getElementById('marksCalcPercentage');
        const gradeEl = document.getElementById('marksCalcGrade');
        const statusEl = document.getElementById('marksCalcStatus');

        if (totalEl) totalEl.textContent = total;
        if (pctEl) pctEl.textContent = `${percentage}%`;
        if (gradeEl) {
            gradeEl.textContent = grade;
            gradeEl.className = `grade-badge ${getGradeClass(grade)}`;
        }
        if (statusEl) {
            statusEl.textContent = status;
            statusEl.className = `status-pill ${status === 'PASS' ? 'pass' : 'fail'}`;
        }
    };

    intInput?.addEventListener('input', recalculate);
    extInput?.addEventListener('input', recalculate);
    subSelect?.addEventListener('change', recalculate);
}

async function saveMarksSubmit() {
    const payload = {
        studentId: parseInt(document.getElementById('marksStudentSelect').value),
        subjectId: parseInt(document.getElementById('marksSubjectSelect').value),
        examinationId: parseInt(document.getElementById('marksExamSelect').value),
        internalMarks: parseFloat(document.getElementById('marksInternal').value || 0),
        externalMarks: parseFloat(document.getElementById('marksExternal').value || 0)
    };

    try {
        const res = await fetch('/api/marks', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        bootstrap.Modal.getInstance(document.getElementById('marksModal')).hide();
        showToast(json.message, 'success');
        loadMarks();
        loadDashboard();
    } catch (err) {
        showToast('Marks entry failed: ' + err.message, 'error');
    }
}

/* ===================================================================
   DIGITAL MARKSHEET & RESULTS MODULE
   =================================================================== */
function initResultsView() {
    populateStudentSelect('marksheetStudentSelect');
    populateExamSelects();
}

async function generateMarksheetSubmit() {
    const studentId = document.getElementById('marksheetStudentSelect')?.value;
    const examId = document.getElementById('marksheetExamSelect')?.value;

    if (!studentId || !examId) {
        showToast('Please select both a student and an examination', 'warning');
        return;
    }

    try {
        const res = await fetch(`/api/results/marksheet?studentId=${studentId}&examId=${examId}`);
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        renderDigitalMarksheet(json.data);
    } catch (err) {
        showToast('Error generating marksheet: ' + err.message, 'error');
    }
}

function renderDigitalMarksheet(sheet) {
    const card = document.getElementById('digitalMarksheetCard');
    if (!card) return;

    card.classList.remove('d-none');
    card.classList.add('fade-in-section');

    document.getElementById('msCollegeName').textContent = sheet.institutionName;
    document.getElementById('msCollegeSub').textContent = sheet.institutionSubHeader;
    document.getElementById('msCollegeAddress').textContent = sheet.institutionAddress;

    document.getElementById('msStudentName').textContent = sheet.studentName;
    document.getElementById('msStudentId').textContent = `#${sheet.studentId}`;
    document.getElementById('msUsn').textContent = sheet.usn;
    document.getElementById('msDept').textContent = `${sheet.departmentName} (${sheet.departmentCode})`;
    document.getElementById('msSemester').textContent = `Semester ${sheet.semester} (${sheet.academicYear})`;
    document.getElementById('msExam').textContent = `${sheet.examName} [${sheet.examCode}]`;

    const tbody = document.getElementById('msTableBody');
    if (tbody) {
        tbody.innerHTML = (sheet.subjectMarks || []).map((m, idx) => `
            <tr>
                <td>${idx + 1}</td>
                <td><strong>${escapeHtml(m.subjectCode)}</strong></td>
                <td>${escapeHtml(m.subjectName)}</td>
                <td>${m.credits}</td>
                <td>${m.maxTotalMarks}</td>
                <td>${m.internalMarks}</td>
                <td>${m.externalMarks}</td>
                <td><strong>${m.totalMarks}</strong></td>
                <td><span class="grade-badge ${getGradeClass(m.grade)}">${m.grade}</span></td>
                <td><span class="status-pill ${m.status?.toLowerCase() === 'pass' ? 'pass' : 'fail'}">${m.status}</span></td>
            </tr>
        `).join('');
    }

    document.getElementById('msTotalObtained').textContent = `${sheet.totalMarksObtained} / ${sheet.totalMaxMarks}`;
    document.getElementById('msPercentage').textContent = `${sheet.overallPercentage}%`;
    document.getElementById('msSgpa').textContent = sheet.sgpa;
    document.getElementById('msGrade').textContent = sheet.overallGrade;

    const statusEl = document.getElementById('msResultStatus');
    statusEl.textContent = sheet.resultStatus;
    statusEl.className = `status-pill ${sheet.resultStatus?.toLowerCase() === 'pass' ? 'pass' : 'fail'} fs-6 px-3 py-2`;

    document.getElementById('msDeclarationDate').textContent = sheet.declarationDate;

    // Smooth scroll to marksheet
    card.scrollIntoView({ behavior: 'smooth' });
}

function printMarksheet() {
    window.print();
}

function downloadMarksheetPDF() {
    showToast('Preparing high-resolution PDF download...', 'info');
    setTimeout(() => {
        window.print();
    }, 400);
}

/* ===================================================================
   AUTO-INCREMENT ID INSPECTION CONTROLLER
   =================================================================== */
async function loadAutoIncrementInspection() {
    try {
        const res = await fetch('/api/inspector/auto-increment-status');
        const json = await res.json();
        if (!json.success) throw new Error(json.message);

        const tbody = document.getElementById('inspectorTableBody');
        if (!tbody) return;

        tbody.innerHTML = json.data.map(item => `
            <tr>
                <td><strong>${escapeHtml(item.entityName)}</strong></td>
                <td><code>${escapeHtml(item.tableName)}</code></td>
                <td><code>${escapeHtml(item.primaryKeyColumn)}</code></td>
                <td><span class="badge bg-success bg-opacity-10 text-success fw-bold"><i class="bi bi-check-circle-fill me-1"></i>${escapeHtml(item.strategy)}</span></td>
                <td><strong>${item.totalRecords}</strong></td>
                <td><span class="pk-badge">#${item.maxId}</span></td>
                <td><span class="pk-badge" style="background: #FDF4FF; color: #9333EA; border-color: #F0ABFC;">#${item.nextExpectedId}</span></td>
                <td>
                    <div class="d-flex gap-1 flex-wrap">
                        ${(item.sampleIds || []).map(id => `<span class="badge bg-light text-dark">#${id}</span>`).join('')}
                    </div>
                </td>
            </tr>
        `).join('');

    } catch (err) {
        showToast('Error loading inspector: ' + err.message, 'error');
    }
}

/* ===================================================================
   HELPERS & DROPDOWN POPULATORS
   =================================================================== */
function populateDepartmentSelect(elementId, includeAllOption = false) {
    const el = document.getElementById(elementId);
    if (!el) return;

    let html = includeAllOption ? '<option value="">All Departments</option>' : '<option value="">Select Department</option>';
    html += state.departments.map(d => `<option value="${d.id}">${escapeHtml(d.departmentCode)} - ${escapeHtml(d.name)}</option>`).join('');
    el.innerHTML = html;
}

function populateExamSelects() {
    ['filterMarksExam', 'marksExamSelect', 'marksheetExamSelect'].forEach(id => {
        const el = document.getElementById(id);
        if (!el) return;
        let html = id === 'filterMarksExam' ? '<option value="">All Examinations</option>' : '<option value="">Select Examination</option>';
        html += state.examinations.map(e => `<option value="${e.id}">${escapeHtml(e.examName)} (${escapeHtml(e.examCode)})</option>`).join('');
        el.innerHTML = html;
    });
}

async function populateStudentSelect(elementId) {
    const el = document.getElementById(elementId);
    if (!el) return;
    try {
        const res = await fetch('/api/students?all=true');
        const json = await res.json();
        if (json.success) {
            el.innerHTML = '<option value="">Select Student</option>' +
                json.data.map(s => `<option value="${s.id}">[#${s.id}] ${escapeHtml(s.usn)} - ${escapeHtml(s.fullName)} (Sem ${s.semester})</option>`).join('');
        }
    } catch (e) {}
}

async function populateSubjectSelect(elementId) {
    const el = document.getElementById(elementId);
    if (!el) return;
    if (state.subjects.length === 0) await loadSubjects();
    el.innerHTML = '<option value="">Select Subject</option>' +
        state.subjects.map(s => `<option value="${s.id}">[#${s.id}] ${escapeHtml(s.subjectCode)} - ${escapeHtml(s.subjectName)}</option>`).join('');
}

function getGradeClass(grade) {
    if (!grade) return 'f';
    const clean = grade.toLowerCase().replace('+', '-plus');
    return clean;
}

function getInitials(name) {
    if (!name) return 'U';
    const parts = name.trim().split(/\s+/);
    if (parts.length === 1) return parts[0].substring(0, 2).toUpperCase();
    return (parts[0][0] + parts[parts.length - 1][0]).toUpperCase();
}

function escapeHtml(str) {
    if (!str) return '';
    return String(str)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#039;');
}

/* ===================================================================
   TOAST NOTIFICATION ENGINE
   =================================================================== */
function showToast(message, type = 'info') {
    let container = document.getElementById('toastContainer');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toastContainer';
        container.className = 'toast-container-erp';
        document.body.appendChild(container);
    }

    const iconMap = {
        'success': 'bi-check-circle-fill',
        'error': 'bi-exclamation-triangle-fill',
        'warning': 'bi-exclamation-circle-fill',
        'info': 'bi-info-circle-fill'
    };

    const toast = document.createElement('div');
    toast.className = `erp-toast ${type}`;
    toast.innerHTML = `
        <i class="bi ${iconMap[type] || 'bi-info-circle-fill'} toast-icon"></i>
        <div class="toast-message">${escapeHtml(message)}</div>
    `;

    container.appendChild(toast);

    setTimeout(() => {
        toast.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(100%)';
        setTimeout(() => toast.remove(), 400);
    }, 4000);
}
