function actualizarActivoUsuario(usuarioId, e) {
	$.ajax({
		type: 'post',
		url: contextPath + 'usuarios/actualizar/'+usuarioId+'/activo/'+e.checked,
		success: function(response) {
			console.log(response);
		}
	});
}

function resetearContrasena(usuarioId) {
	$("#usuarioResetearContrasenaModal").modal("show");
	$("#usuarioResetearContrasenaForm #usuarioId").val(usuarioId);
	$("#usuarioResetearContrasenaForm").data('bootstrapValidator').resetForm();
	$("#usuarioResetearContrasenaForm")[0].reset();
}

usuarioResetearContrasenaFormSettings();

function usuarioResetearContrasenaFormSettings() {
    $("#usuarioResetearContrasenaForm").bootstrapValidator({
        feedbackIcons: {
            valid: 'glyphicon glyphicon-ok',
            invalid: 'glyphicon glyphicon-remove',
            validating: 'glyphicon glyphicon-refresh'
        },
        fields: {
            'contrasena': {
                validators: {
                    notEmpty: {
                        message: 'La Contraseña es obligatoria'
                    },
                    callback: {
                        message: "",
                        callback: function (value, validator, $field) {

                            let errores = [];

                            // Reglas de longitud
                            if (value.length < 8) errores.push("- Al menos 8 caracteres");
                            if (value.length > 50) errores.push("- No más de 50 caracteres");

                            // Reglas de seguridad
                            if (!/[A-Z]/.test(value)) errores.push("- Al menos una mayúscula");
                            if (!/[a-z]/.test(value)) errores.push("- Al menos una minúscula");
                            if (!/[0-9]/.test(value)) errores.push("- Al menos un número");
                            if (!/[\W_]/.test(value)) errores.push("- Al menos un caracter especial");

                            if (errores.length > 0) {
                                return {
                                    valid: false,
                                    message:
                                        "La Contraseña debe cumplir:<br>" +
                                        errores.join("<br>")
                                };
                            }

                            return true;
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
					$("#usuarioResetearContrasenaModal").modal("hide");
					$form.data('bootstrapValidator').resetForm();
					$form[0].reset();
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
    });
}

$("#agregarUsuario").click(function() {
	$("#usuarioForm").data("bootstrapValidator").resetForm();
	$("#usuarioModalTitle").text("Agregar Usuario");
	$("#usuarioModal").modal("show");
});

function eliminarUsuario(usuarioId, nombre) {
	swal({
        title: "Eliminar",
        text: '¿Est\u00E1 seguro de eliminar el Usuario "' + nombre + '"?',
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
            	  url : contextPath + 'usuarios/' + usuarioId + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: 'Usuario "' + nombre + '" eliminado',
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $("#filButtonUsuarios").click();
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

usuarioFormSettings();

function usuarioFormSettings() {
	$("#usuarioForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		fields : {
			'nombres' : {
				validators : {
					notEmpty : {
						message : 'Los Nombres son obligatorios'
					},
					stringLength : {
						max : 100,
						message : 'Los Nombres son m&aacute;ximo 100 caracteres'
					}
				}
			},
			'apellidos' : {
				validators : {
					notEmpty : {
						message : 'Los Apellidos son obligatorios'
					},
					stringLength : {
						max : 100,
						message : 'Los Apellidos son m&aacute;ximo 100 caracteres'
					}
				}
			},
			'usuario' : {
				validators : {
					notEmpty : {
						message : 'El Usuario es obligatorio'
					},
					stringLength : {
						max : 50,
						message : 'El Usuario es m&aacute;ximo 50 caracteres'
					},
					regexp: {
                        regexp: /^[\w]+$/,
                        message: 'Solo N&uacute;meros y Letras'
                    }
				}
			},
			'email' : {
				validators : {
					notEmpty : {
						message : 'El E-mail es obligatorio'
					},
					stringLength : {
						max : 50,
						message : 'El E-mail es m&aacute;ximo 50 caracteres'
					},
					emailAddress: {
                        message: 'Formato de E-mail incorrecto'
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
					$("#filButtonUsuarios").click();
					$("#usuarioModal").modal("hide");
					$form.data('bootstrapValidator').resetForm();
					$form[0].reset();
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
    });
}