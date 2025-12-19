$(document).on('click', '#filButtonModuloBuscar', function() {
	$("#moduloModal #filNombre").val("");
	$("#moduloModal #filDescripcion").val("");
	$("#moduloModal").modal("show");
	$("#moduloModal #filButtonModulos").click();
	$("#moduloModal #fromButton").val("#filButtonModuloBuscar");
});

$(document).on('click', '#modulosModalTable .seleccionarModuloButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	
	var fromButton = $("#moduloModal #fromButton").val();
	if (fromButton == "#filButtonModuloBuscar") {
		$("#permisoFormFiltrar #filModulo").val(id);
		$("#permisoFormFiltrar #filModuloNombre").val(nombre);
		$("#moduloModal").modal("hide");
		$("#permisoFormFiltrar #filButtonModuloLimpiar").removeClass('hide');
	}
});

$(document).on('click', '#filButtonModuloLimpiar', function() {
	$("#filModulo").val('');
	$("#filModuloNombre").val('TODOS');
	$("#filButtonModuloLimpiar").addClass('hide');
});


$("#agregarPermiso").click(function() {
	$.ajax({
		type : 'get',
		url : contextPath + 'permisos/-1',
		success : function(response) {
			$("#permisoModal").replaceWith(response);
			permisoFormSettings();
		},
		complete : function(response) {
			$("#permisoModalTitle").text("Agregar Permiso");
			$("#permisoModal").modal("show");
		}
	});
});

function editarPermiso(permisoId) {
	$.ajax({
		type: 'get',
		url: contextPath + 'permisos/' + permisoId,
		success: function(response) {
			$("#permisoModal").replaceWith(response);
			permisoFormSettings();
		},
		complete: function(response) {
			$("#permisoModalTitle").text("Editar Permiso");
			$("#permisoModal").modal("show");
		}
	});
}

function eliminarPermiso(permisoId, nombre) {
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el Permiso "' + nombre + '"?',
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
            	  url : contextPath + 'permisos/' + permisoId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'Permiso "' + nombre + '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $("#filButtonPermisos").click();
            		  } else if (response.status == 'ERROR') {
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

permisoFormSettings();

function permisoFormSettings() {
	$("#permisoForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		exclude: false,
		fields : {
			'nombre' : {
				validators : {
					notEmpty : {
						message : 'El Nombre es obligatorio'
					},
					stringLength : {
						max : 50,
						message : 'El Nombre es m&aacute;ximo 50 caracteres'
					},
					regexp: {
                        regexp: /^[\u00F1A\u00D1A-Za-z _]*[\u00F1\u00D1A-Za-z][\u00F1\u00D1A-Za-z _]*$/,
                        message: 'Solo N&uacute;meros, Letras y Espacios. No se permiten t&iacute;ldes.'
                    }
				}
			},
			'descripcion' : {
				validators : {
					notEmpty : {
						message : 'La Descripci\u00F3n es obligatoria'
					},
					stringLength : {
						max : 50,
						message : 'La Descripci\u00F3n es m\u00E1ximo 250 caracteres'
					}
				}
			},
			'modulo.nombre' : {
				excluded: false,
				validators: {
					callback: {
						message: 'El M&oacute;dulo es obligatorio',
						callback: function(value, validator, $field) {
							var moduloId = $('#permisoForm #moduloId').val();
							return $.trim(moduloId).length > 0;
						}
					}
				}
			}
		}
	})
	.on('success.form.bv', function(e, data) {
		e.preventDefault();
		var $form = $(e.target);
		main.toUpperCaseInputs();
		$.ajax({
			type : $form.attr('method'),
			url : $form.attr('action'),
			data : $form.serialize(),
			success : function(response) {
				if (response.status == 'SUCCESS') {
					swal({
			            title : "&Eacute;xito",
			            text: response.message,
			            type : "success",
			            timer : 3000,
			            confirmButtonText : "Aceptar"
			          }).catch(swal.noop);
					$("#filButtonPermisos").click();
					$("#permisoModal").modal("hide");
				} else if (response.status == 'ERROR') {
					swal({
			            title : "Error",
			            text: 'Error al guardar: ' + response.message,
			            type : "error",
			            confirmButtonText : "Aceptar"
			          }).catch(swal.noop);
					console.log(response);
				} else if (response.status == 'EXIST') {
					swal({
			            title : "Error",
			            text: response.message,
			            type : "error",
			            confirmButtonText : "Aceptar"
			          }).catch(swal.noop);
				}
			}
		});
    });
}


$(document).on('click', '#permisoForm #moduloButtonBuscar', function() {
	$("#moduloModal #filNombre").val("");
	$("#moduloModal #filDescripcion").val("");
	$("#moduloModal #fromButton").val("#permisoForm #moduloButtonBuscar");
	$("#moduloModal").modal("show");
	$("#moduloModal #filButtonModulos").click();
});

$(document).on('click', '#modulosModalTable .seleccionarModuloButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	
	var fromButton = $("#moduloModal #fromButton").val();
	if (fromButton == "#permisoForm #moduloButtonBuscar") {
		$("#permisoForm #moduloId").val(id);
		$("#permisoForm #modulo").val(nombre);
		$("#permisoForm").bootstrapValidator('revalidateField', "modulo.nombre");
		$("#permisoForm #moduloButtonLimpiar").removeClass('hide');
		$("#moduloModal").modal("hide");
		
		var permiso = $('#permisoForm #nombre').val();
		var codigo = generarCodigo(nombre, permiso);
		codigo = main.textToSlug(codigo);
		$("#permisoForm #codigo").val(codigo);
		$("#permisoForm #codigoSpan").text(codigo);
	}
});

$(document).on('click', '#permisoForm #moduloButtonLimpiar', function() {
	$("#permisoForm #moduloId").val('');
	$("#permisoForm #modulo").val('');
	$("#permisoForm").bootstrapValidator('revalidateField', "modulo.nombre");
	$("#permisoForm #moduloButtonLimpiar").addClass('hide');
});


$(document).on('keyup keypress blur', '#permisoForm #nombre', function() {
	var nombre = $(this).val();
	var modulo = $('#permisoForm #modulo').val();
	var codigo = generarCodigo(modulo, nombre);
	$("#permisoForm #codigo").val(codigo);
	$("#permisoForm #codigoSpan").text(codigo);
});

function generarCodigo(nombreModulo, nombrePermiso) {
	var codigo = nombreModulo + ' ' + nombrePermiso;
	codigo = main.textToSlug(codigo);
	return codigo;
}
