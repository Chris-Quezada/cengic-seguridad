$("#agregarModulo").click(function() {
	$.ajax({
		type : 'get',
		url : contextPath + 'modulos/-1',
		success : function(response) {
			$("#moduloModal").replaceWith(response);
			moduloFormSettings();
		},
		complete : function(response) {
			$("#moduloModalTitle").text("Agregar M\u00F3dulo");
			$("#moduloModal").modal("show");
		}
	});
});

function editarModulo(moduloId) {
	$.ajax({
		type: 'get',
		url: contextPath + 'modulos/' + moduloId,
		success: function(response) {
			$("#moduloModal").replaceWith(response);
			moduloFormSettings();
		},
		complete: function(response) {
			$("#moduloModalTitle").text("Editar M\u00F3dulo");
			$("#moduloModal").modal("show");
		}
	});
}

function eliminarModulo(moduloId, nombre) {
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el M\u00F3dulo "' + nombre + '"?',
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
            	  url : contextPath + 'modulos/' + moduloId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'M\u00F3dulo "' + nombre+ '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $("#filButtonModulos").click();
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

moduloFormSettings();

function moduloFormSettings() {
	$("#moduloForm").bootstrapValidator({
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
			'icono' : {
				validators : {
					notEmpty : {
						message : 'El Icono es obligatorio'
					},
					stringLength : {
						max : 50,
						message : 'El Icono es m\u00E1ximo 50 caracteres'
					}
				}
			},
			'color' : {
				validators : {
					notEmpty : {
						message : 'El Color es obligatorio'
					},
					stringLength : {
						max : 50,
						message : 'El Color es m\u00E1ximo 50 caracteres'
					},
					hexColor: {
						message: 'El Color es invalido'
					}
				}
			},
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
					$("#filButtonModulos").click();
					$("#moduloModal").modal("hide");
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
	
	$('#colorPicker')
    	.colorpicker()
	    .on('showPicker changeColor', function(e) {
	        $('#moduloForm').bootstrapValidator('revalidateField', 'color');
	    });
}
