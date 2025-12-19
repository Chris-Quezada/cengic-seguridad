cambiarContrasenaFormSettings();

function cambiarContrasenaFormSettings() {
	$("#cambiarContrasenaForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		fields : {
			'contrasenaActual' : {
				validators : {
					stringLength : {
						max : 50,
						message : 'La Contrase&ntilde;a Actual es m&aacute;ximo 50 caracteres'
					},
					callback: {
						message: 'La Contrase&ntilde;a Actual es incorrecta',
						callback: function(value, validator, $field) {
							var ret = false;
							if ($.trim(value).length > 0) {
								$.ajax({
									type : 'get',
									async : false,
									url : contextPath + '/mis-datos/actualizar/contrasena/' + value,
									success : function(response) {
										ret = response.data;
									}
								});
							}
							return ret;
						}
					}
				}
			},
			'contrasenaNueva' : {
				validators : {
					notEmpty : {
						message : 'La Contrase&ntilde;a Nueva es obligatoria'
					},
					stringLength : {
						max : 50,
						message : 'La Contrase&ntilde;a Nueva es m&aacute;ximo 50 caracteres'
					},
					identical : {
						field : 'confirmarContrasenaNueva',
						message : 'Las contrase&ntilde;as no coinciden'
					}
				}
			},
			'confirmarContrasenaNueva' : {
				validators : {
					notEmpty : {
						message : 'La Confirmaci&oacute;n de Contrase&ntilde;a Nueva es obligatoria'
					},
					stringLength : {
						max : 50,
						message : 'La Confirmaci&oacute;n de Contrase&ntilde;a Nueva es m&aacute;ximo 50 caracteres'
					},
					identical : {
						field : 'contrasenaNueva',
						message : 'Las contrase&ntilde;as no coinciden'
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
					$("#cambiarContrasenaForm").data('bootstrapValidator').resetForm();
					$("#cambiarContrasenaForm")[0].reset();
					cambiarContrasenaFormSettings();
				} else if (response.status == 'ERROR') {
					swal({
			            title : "Error",
			            text: 'Error al guardar: ' + response.data,
			            type : "error",
			            confirmButtonText : "Aceptar"
			          }).catch(swal.noop);
					console.log(response);
				}
			}
		});
    });
}
