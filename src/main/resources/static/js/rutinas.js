// Para insertar información en el modal según el registro seleccionado
//document.addEventListener('DOMContentLoaded', function () {
//    const confirmModal = document.getElementById('confirmModal');
//
//    if (confirmModal) {
//        confirmModal.addEventListener('show.bs.modal', function (event) {
//            const button = event.relatedTarget;
//
//            document.getElementById('modalId').value =
//                    button.getAttribute('data-bs-id');
//
//            document.getElementById('modalDescripcion').textContent =
//                    button.getAttribute('data-bs-descripcion');
//        });
//    }
//});

document.addEventListener('DOMContentLoaded', () => {
    const m = document.getElementById('confirmModal'); 
    if (m)m.addEventListener('show.bs.modal', e => {
        const b = e.relatedTarget; document.getElementById('modalId').value = b.dataset.bsId; document.getElementById('modalDescripcion').textContent = b.dataset.bsDescripcion; 
    }); 
});