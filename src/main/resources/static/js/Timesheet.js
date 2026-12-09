
document.getElementById('attendanceSearch').addEventListener('keyup', function() {
    const value = this.value.toLowerCase();
    const rows = document.querySelectorAll('#attendanceTableBody tr');
    
    rows.forEach(row => {
      const text = row.textContent.toLowerCase();
      row.style.display = text.includes(value) ? '' : 'none';
    });
  });

document.addEventListener('DOMContentLoaded', () => { 
    // 1. Get elements safely
    const todayInput = document.getElementById('todayDate'); 
    const timeInInput = document.getElementById('timeIn');
    const timeOutInput = document.getElementById('timeOut');
    const statusSelect = document.getElementById('statusSelect');
    const timeInBtn = document.getElementById('timeInBtn');
    const timeOutBtn = document.getElementById('timeOutBtn');

    // 2. Set current date on load as default (Only if element exists)
    if (todayInput && !todayInput.value) { 
        todayInput.value = new Date().toISOString().split('T')[0]; 
    } 

    // 3. Helper function to format 24h clock strings (HH:MM) 
    function getTimeString() { 
        const now = new Date(); 
        const hours = String(now.getHours()).padStart(2, '0'); 
        const minutes = String(now.getMinutes()).padStart(2, '0'); 
        return `${hours}:${minutes}`; 
    } 

    // 4. Time Button Interactions (With null checks)
    if (timeInBtn && timeInInput) {
        timeInBtn.addEventListener('click', () => { 
            timeInInput.value = getTimeString(); 
        }); 
    }

    if (timeOutBtn && timeOutInput) {
        timeOutBtn.addEventListener('click', () => { 
            timeOutInput.value = getTimeString(); 
        }); 
    }

    // 5. Handle Date Changes Safely 
    if (todayInput) {
        todayInput.addEventListener('change', (e) => { 
            console.log("Selected Date Updated:", e.target.value); 
        }); 
    }

    // 6. Handle Status Adjustments 
    if (statusSelect && timeInInput && timeOutInput) {
        statusSelect.addEventListener('change', (e) => { 
            const status = e.target.value; 
            console.log("Status changed to:", status); 
            
            if (['Absent', 'Holiday', 'Sunday'].includes(status)) { 
                timeInInput.value = ''; 
                timeOutInput.value = ''; 
                timeInInput.disabled = true; 
                timeOutInput.disabled = true; 
            } else { 
                timeInInput.disabled = false; 
                timeOutInput.disabled = false; 
            } 
        }); 
    }
});
