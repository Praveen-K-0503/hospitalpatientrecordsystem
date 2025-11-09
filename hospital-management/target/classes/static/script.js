const API_BASE = 'http://localhost:8080/api/patients';

// Tab functionality
function showTab(tabName) {
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    document.querySelectorAll('.tab-button').forEach(btn => {
        btn.classList.remove('active');
    });
    
    document.getElementById(tabName).classList.add('active');
    event.target.classList.add('active');
    
    if (tabName === 'view-patients') {
        loadPatients('all');
    }
}

// Patient type selector
document.addEventListener('DOMContentLoaded', function() {
    const patientTypeRadios = document.querySelectorAll('input[name="patientType"]');
    patientTypeRadios.forEach(radio => {
        radio.addEventListener('change', function() {
            const inpatientFields = document.getElementById('inpatient-fields');
            const outpatientFields = document.getElementById('outpatient-fields');
            
            if (this.value === 'inpatient') {
                inpatientFields.style.display = 'block';
                outpatientFields.style.display = 'none';
            } else {
                inpatientFields.style.display = 'none';
                outpatientFields.style.display = 'block';
            }
        });
    });
});

// Form submission
document.getElementById('patientForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    
    const patientType = document.querySelector('input[name="patientType"]:checked').value;
    const patientData = {
        name: document.getElementById('name').value,
        diagnosis: document.getElementById('diagnosis').value
    };
    
    if (patientType === 'inpatient') {
        patientData.roomNumber = document.getElementById('roomNumber').value;
        patientData.bedNumber = document.getElementById('bedNumber').value;
        patientData.ward = document.getElementById('ward').value;
    } else {
        patientData.doctorName = document.getElementById('doctorName').value;
        patientData.consultationFee = parseFloat(document.getElementById('consultationFee').value);
    }
    
    try {
        const response = await fetch(`${API_BASE}/${patientType}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(patientData)
        });
        
        if (response.ok) {
            showNotification('Patient added successfully!', 'success');
            document.getElementById('patientForm').reset();
        } else {
            showNotification('Error adding patient', 'error');
        }
    } catch (error) {
        showNotification('Error: ' + error.message, 'error');
    }
});

// Add notification system
function showNotification(message, type = 'success') {
    const notification = document.createElement('div');
    notification.className = `notification ${type}`;
    notification.innerHTML = `
        <i class="fas ${type === 'success' ? 'fa-check-circle' : 'fa-exclamation-circle'}"></i>
        ${message}
    `;
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.classList.add('show');
    }, 100);
    
    setTimeout(() => {
        notification.classList.remove('show');
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Load patients
async function loadPatients(type) {
    let url = API_BASE;
    if (type === 'active') url += '/active';
    else if (type === 'discharged') url += '/discharged';
    
    try {
        const response = await fetch(url);
        const patients = await response.json();
        displayPatients(patients);
    } catch (error) {
        console.error('Error loading patients:', error);
    }
}

// Display patients
function displayPatients(patients) {
    const patientsList = document.getElementById('patientsList');
    patientsList.innerHTML = '';
    
    patients.forEach(patient => {
        const patientCard = document.createElement('div');
        patientCard.className = 'patient-card';
        
        const isInPatient = patient.roomNumber !== undefined;
        const specificInfo = isInPatient 
            ? `Room: ${patient.roomNumber || 'N/A'}, Bed: ${patient.bedNumber || 'N/A'}, Ward: ${patient.ward || 'N/A'}`
            : `Doctor: ${patient.doctorName || 'N/A'}, Fee: $${patient.consultationFee || 0}`;
        
        const statusIcon = patient.status === 'ADMITTED' || patient.status === 'CONSULTING' ? 
            '<i class="fas fa-heartbeat" style="color: #27ae60;"></i>' : 
            '<i class="fas fa-check-circle" style="color: #3498db;"></i>';
        
        const typeIcon = isInPatient ? '<i class="fas fa-bed"></i>' : '<i class="fas fa-stethoscope"></i>';
        
        patientCard.innerHTML = `
            <h3><i class="fas fa-user"></i> ${patient.name} <span style="color: #7f8c8d;">(ID: ${patient.id})</span></h3>
            <div class="patient-info">
                <div>${typeIcon} <strong>Type:</strong> ${isInPatient ? 'InPatient' : 'OutPatient'}</div>
                <div><i class="fas fa-diagnoses"></i> <strong>Diagnosis:</strong> ${patient.diagnosis}</div>
                <div>${statusIcon} <strong>Status:</strong> <span class="status-badge status-${patient.status.toLowerCase()}">${patient.status}</span></div>
                <div><i class="fas fa-info-circle"></i> <strong>Details:</strong> ${specificInfo}</div>
            </div>
            ${patient.status !== 'DISCHARGED' && patient.status !== 'CONSULTATION_COMPLETED' ? 
                `<button class="discharge-btn" onclick="dischargePatient(${patient.id})"><i class="fas fa-sign-out-alt"></i> Discharge</button>` : ''}
        `;
        
        patientsList.appendChild(patientCard);
    });
}

// Discharge patient
async function dischargePatient(id) {
    if (confirm('Are you sure you want to discharge this patient?')) {
        try {
            const response = await fetch(`${API_BASE}/${id}/discharge`, {
                method: 'PUT'
            });
            
            if (response.ok) {
                showNotification('Patient discharged successfully!', 'success');
                loadPatients('all');
            } else {
                showNotification('Error discharging patient', 'error');
            }
        } catch (error) {
            showNotification('Error: ' + error.message, 'error');
        }
    }
}

// Search patients
async function searchPatients() {
    const searchTerm = document.getElementById('searchInput').value;
    if (!searchTerm) {
        loadPatients('all');
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE}/search?name=${encodeURIComponent(searchTerm)}`);
        const patients = await response.json();
        displayPatients(patients);
    } catch (error) {
        console.error('Error searching patients:', error);
    }
}

// Generate report
async function generateReport() {
    try {
        const response = await fetch(`${API_BASE}/report`);
        const report = await response.text();
        document.getElementById('reportContent').textContent = report;
    } catch (error) {
        console.error('Error generating report:', error);
    }
}