$(document).on('click', '#filButtonModuloBuscar', function() {
	$("#moduloModal #filNombre").val("");
	$("#moduloModal #filDescripcion").val("");
	$("#moduloModal").modal("show");
	$("#moduloModal #filButtonModulos").click();
	$("#moduloModal #fromButton").val("#filButtonModuloBuscar")
});

$(document).on('click', '#modulosModalTable .seleccionarModuloButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	
	var fromButton = $("#moduloModal #fromButton").val();
	if (fromButton == "#filButtonModuloBuscar") {
		$("#filModulo").val(id);
		$("#filModuloNombre").val(nombre);
		$("#filButtonModuloLimpiar").removeClass('hide');
		$("#moduloModal").modal("hide");
	}
	
});

$(document).on('click', '#filButtonModuloLimpiar', function() {
	$("#filModulo").val('');
	$("#filModuloNombre").val('TODOS');
	$("#filButtonModuloLimpiar").addClass('hide');
});

$("#agregarRol").click(function() {
	$.ajax({
		type : 'get',
		url : contextPath + 'roles/-1',
		success : function(response) {
			$("#rolModal").replaceWith(response);
			rolFormSettings();
		},
		complete : function(response) {
			$("#rolModalTitle").text("Agregar Rol");
			$("#rolModal").modal("show");
		}
	});
});

function editarRol(rolId) {
	$.ajax({
		type: 'get',
		url: contextPath + 'roles/' + rolId,
		success: function(response) {
			$("#rolModal").replaceWith(response);
			rolFormSettings();
		},
		complete: function(response) {
			$("#rolModalTitle").text("Editar Rol");
			$("#rolModal").modal("show");
		}
	});
}

function eliminarRol(rolId, nombre) {
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el Rol "' + nombre + '"?',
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
            	  url : contextPath + 'roles/' + rolId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'Rol "' + nombre + '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $("#filButtonRoles").click();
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

rolFormSettings();

function rolFormSettings() {
	$("#rolForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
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
                        regexp: /^[\w]+$/,
                        message: 'Solo N&uacute;meros y Letras'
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
							var moduloId = $('#rolForm #moduloId').val();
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
					$("#filButtonRoles").click();
					$("#rolModal").modal("hide");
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
    });
}


$(document).on('click', '#rolForm #moduloButtonBuscar', function() {
	$("#moduloModal #filNombre").val("");
	$("#moduloModal #filDescripcion").val("");
	$("#moduloModal").modal("show");
	$("#moduloModal #filButtonModulos").click();
	$("#moduloModal #fromButton").val('#rolForm #moduloButtonBuscar');
});

$(document).on('click', '#modulosModalTable .seleccionarModuloButton', function() {
	var id = $(this).attr('data-id');
	var nombre = $(this).attr('data-nombre');
	
	var fromButton = $("#moduloModal #fromButton").val();
	if (fromButton == '#rolForm #moduloButtonBuscar') {
		$("#rolForm #moduloId").val(id);
		$("#rolForm #modulo").val(nombre);
		$("#rolForm").bootstrapValidator('revalidateField', "modulo.nombre");
		$("#rolForm #moduloButtonLimpiar").removeClass('hide');
		$("#moduloModal").modal("hide");
	}
	
});

$(document).on('click', '#rolForm #moduloButtonLimpiar', function() {
	$("#rolForm #moduloId").val('');
	$("#rolForm #modulo").val('');
	$("#rolForm").bootstrapValidator('revalidateField', "modulo.nombre");
	$("#rolForm #moduloButtonLimpiar").addClass('hide');
});
