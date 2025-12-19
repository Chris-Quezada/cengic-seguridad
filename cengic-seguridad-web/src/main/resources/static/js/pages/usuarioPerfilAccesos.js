function eliminarModulo(moduloId, nombre) {
	var usuarioId = $("#usuarioId").val();
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el M\u00F3dulo "' + nombre + '"? Se eliminar\u00E1n el Rol, sus Permisos y no podr\u00E1 recuperarse.',
        type: "question",
        showCancelButton: true,
        confirmButtonColor: "#DD6B55",
        confirmButtonText: "Si",
        cancelButtonText: "No"
      }).then(
          function (isConfirm) {
            if (isConfirm) {
              $.ajax({
            	  type : 'post',
            	  url : contextPath + 'usuarios/' + usuarioId + '/modulos/' + moduloId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'M\u00F3dulo "' + nombre+ '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $('#usuarioPerfilPermisos').addClass('hide');
            			  $('#usuarioModulosTable').DataTable().ajax.reload();
            		  } else {
            			  swal({
            				  title : "Error",
							   text: 'Error al guardar: ' + response.message,
							   type : "error",
							   confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  console.log(response);
            		  }
            	  }
              });
            }
          }
      ).catch(swal.noop);
}


function eliminarPermiso(permisoId, nombre) {
	var usuarioId = $("#usuarioId").val();
	var moduloId = $("#moduloId").val();
	
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el Permiso "' + nombre + '"? No podr\u00E1 recuperarse.',
        type: "question",
        showCancelButton: true,
        confirmButtonColor: "#DD6B55",
        confirmButtonText: "Si",
        cancelButtonText: "No"
      }).then(
          function (isConfirm) {
            if (isConfirm) {
              $.ajax({
            	  type : 'post',
            	  url : contextPath + 'usuarios/' + usuarioId + '/modulos/' + moduloId + '/permisos/' + permisoId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'Permiso "' + nombre + '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $('#usuarioPermisosTable').DataTable().ajax.reload();
            		  } else {
            			  swal({
            				  title : "Error",
							   text: 'Error al guardar: ' + response.message,
							   type : "error",
							   confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  console.log(response);
            		  }
            	  }
              });
            }
          }
      ).catch(swal.noop);
}


$(document).on('click', '#agregarUsuarioModuloButton', function() {
	$("#moduloModalAgregar #filNombre").val("");
	$("#moduloModalAgregar #filDescripcion").val("");
	$("#moduloModalAgregar").modal("show");
	$("#moduloModalAgregar #filButtonModalModulos").click();
});


$(document).on('click', '#modulosModalAgregarTable .agregarModuloButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	var usuarioId = $("#usuarioId").val();
	
	$.ajax({
		type: 'post',
		url: contextPath + 'usuarios/' + usuarioId + '/modulos/' + id + '/agregar',
		success: function(response) {
			console.log(response);
			if (response.status == 'SUCCESS') {
				$.smallBox({
					title : "Exito",
					content : "Se agreg&oacute; correctamente.",
					color : "#739E73",
					iconSmall : "fas fa-check",
					timeout : 5000
				});
				$('#usuarioModulosTable').DataTable().ajax.reload();
			} else {
				$.smallBox({
					title : "Error",
					content : "No se puede agregar",
					color : "#C46A69",
					iconSmall : "fas fa-exclamation-triangle",
					timeout : 5000
				});
			}
		},
		complete: function(response) {
			
		}
	});
});


$(document).on('click', '#rolButtonBuscar', function() {
	$("#rolModal #filNombre").val("");
	$("#rolModal #filDescripcion").val("");
	$("#rolModal").modal("show");
	$("#rolModal #filButtonModalRoles").click();
});

$(document).on('click', '#rolesModalTable .seleccionarRolButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	
	$("#rolId").val(id);
	$("#rolNombre").val(nombre);
	
	var usuarioId = $("#usuarioId").val();
	var moduloId = $("#moduloId").val();
	
	$.ajax({
		type: 'post',
		url: contextPath + 'usuarios/' + usuarioId + '/modulos/' + moduloId + '/rol/' + id + '/actualizar',
		success: function(response) {
			if (response.status == 'SUCCESS') {
				$.smallBox({
					title : "Exito",
					content : "Se agreg&oacute; correctamente.",
					color : "#739E73",
					iconSmall : "fas fa-check",
					timeout : 5000
				});
				$('#usuarioModulosTable').DataTable().ajax.reload();
				$("#rolModal").modal("hide");
			} else {
				$.smallBox({
					title : "Error",
					content : "No se puede agregar",
					color : "#C46A69",
					iconSmall : "fas fa-exclamation-triangle",
					timeout : 5000
				});
			}
		},
		complete: function(response) {
			
		}
	});
	
});


$(document).on('click', '#agregarUsuarioPermisoButton', function() {
	$("#permisoModalAgregar #filNombre").val("");
	$("#permisoModalAgregar #filDescripcion").val("");
	$("#permisoModalAgregar").modal("show");
	$("#permisoModalAgregar #filButtonPermisos").click();
});

$(document).on('click', '#permisosModalAgregarTable .agregarPermisoButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	var usuarioId = $("#usuarioId").val();
	var moduloId = $("#moduloId").val();
	
	$.ajax({
		type: 'post',
		url: contextPath + 'usuarios/' + usuarioId + '/modulos/' + moduloId + '/permisos/' + id + '/agregar',
		success: function(response) {
			if (response.status == 'SUCCESS') {
				$.smallBox({
					title : "Exito",
					content : "Se agreg&oacute; correctamente.",
					color : "#739E73",
					iconSmall : "fas fa-check",
					timeout : 5000
				});
				$('#usuarioPermisosTable').DataTable().ajax.reload();
			} else {
				$.smallBox({
					title : "Error",
					content : "No se puede agregar",
					color : "#C46A69",
					iconSmall : "fas fa-exclamation-triangle",
					timeout : 5000
				});
			}
		},
		complete: function(response) {
			
		}
	});
});
