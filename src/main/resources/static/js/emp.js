
function editRecord(id){
    // Changed single quotes to backticks
    window.location.href = `/edit-record?id=${id}`;
}

function deleteRecord(id) {
    Swal.fire({
        title: 'Are you sure?',
        text: "This record will be deleted.",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonColor: '#3085d6',
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'Cancel'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = `/deleteRecord?id=${id}`;
        }
    });
}
