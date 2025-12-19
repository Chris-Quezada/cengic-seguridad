usuarioFormSettings();

function usuarioFormSettings() {
	$("#usuarioPerfilDatosForm").bootstrapValidator({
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