recuperarContrasenaFormSettings();

function recuperarContrasenaFormSettings() {
	$("#recuperarContrasenaForm").bootstrapValidator({
		feedbackIcons : {
			validating : 'glyphicon glyphicon-refresh'
		},
		fields : {
			'email' : {
				validators : {
					notEmpty : {
						message : 'El E-mail es obligatorio'
					},
					emailAddress: {
                        message: 'Formato de E-mail incorrecto'
                    }
				}
			},
			
		}
	})
	.on('success.form.bv', function(e, data) {
		$("#icon-button").addClass("fa-spinner fa-spin");
		$("#icon-button").removeClass("fa-sign-in-alt");
		e.preventDefault();
		var $form = $(e.target);
		$.ajax({
			type : $form.attr('method'),
			url : $form.attr('action'),
			data : $form.serialize(),
			success : function(response) {
				$("#icon-button").removeClass("fa-spinner fa-spin");
				$("#message").text(response.message);
				$("#alert").removeClass("hide");
				if (response.status == 'SUCCESS') {
					$("#alert").addClass("alert-success");
					$("#alert").removeClass("alert-danger");
					$("#icon-button").addClass("fa-check");
					console.log(response);
				} else {
					$("#alert").addClass("alert-danger");
					$("#alert").removeClass("alert-success");
					$("#message").text(response.message);
					$("#icon-button").addClass("fa-sign-in-alt");
					$form.data('bootstrapValidator').resetForm();
					console.log(response);
				}
			}
		});
    });
}