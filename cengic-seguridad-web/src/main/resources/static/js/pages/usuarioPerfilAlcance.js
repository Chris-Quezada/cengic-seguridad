usuarioFormSettings();

function usuarioFormSettings() {
	$("#usuarioPerfilAlcanceForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		fields : {
			'tipoAlcance' : {
				validators : {
					notEmpty : {
						message : 'El Tipo de Alcance es obligatorio'
					},
				}
			},
			'grupoPaisAlcance.id' : {
				validators : {
					notEmpty : {
						message : 'El Grupo de Pa&iacute;ses es obligatorio'
					},
				}
			},
			'paisAlcance.codigo' : {
				validators : {
					notEmpty : {
						message : 'El Pa&iacute;s es obligatorio'
					},
				}
			},
			'grupoZonaAlcance.id' : {
				validators : {
					notEmpty : {
						message : 'El Grupo de Zonas es obligatorio'
					},
				}
			},
			'zonaAlcance.id' : {
				validators : {
					notEmpty : {
						message : 'La Zona es obligatoria'
					},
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

//============================= FUNCION QUE PERMITE CARGAR IGLESIA==============================================
$(document).on("change", "#usuarioPerfilAlcanceForm #zona", function() {
	
	var id 	= $("#usuarioPerfilAlcanceForm #zona").val();
	console.log("Zona Llega : " + id);
	
	$("#usuarioPerfilAlcanceForm #iglesia").val("");
	$("#usuarioPerfilAlcanceForm #iglesia").empty();
	$("#usuarioPerfilAlcanceForm #iglesia").append("<option value=''>- SELECCIONAR -</option>");
	
//	if ($.trim(id).length > 0) {
		
		$.ajax({
			type : "get",
			url : contextPath + "iglesias/filtros?id=" + id ,
			success : function(response) {
				response.data.forEach(function(a, i) {
					$("#usuarioPerfilAlcanceForm #iglesia").append("<option data-zona-numero='" + a.zona.numero + "' " + "value='"+a.id+"'> "+a.nombre+" </option>");
				});
			}
		});
//	}
});

$(document).on('change', "#usuarioPerfilAlcanceForm #tipoAlcance", function() {
	var tipoAlcance = $(this).val();
	
	switch(tipoAlcance) {
		case 'GRUPO DE PAISES':
			$("#grupoPaisDiv").css('display', '');
			$("#paisDiv").css('display', 'none');
			$("#grupoZonaDiv").css('display', 'none');
			$("#zonaDiv").css('display', 'none');
			$("#iglesiaDiv").css('display', 'none');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
			
		case 'PAIS':
			$("#grupoPaisDiv").css('display', 'none');
			$("#paisDiv").css('display', '');
			$("#grupoZonaDiv").css('display', 'none');
			$("#zonaDiv").css('display', 'none');
			$("#iglesiaDiv").css('display', 'none');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
			
		case 'GRUPO DE ZONAS':
			$("#grupoPaisDiv").css('display', 'none');
			$("#paisDiv").css('display', '');
			$("#grupoZonaDiv").css('display', '');
			$("#zonaDiv").css('display', 'none');
			$("#iglesiaDiv").css('display', 'none');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
		
		case 'ZONA':
			$("#grupoPaisDiv").css('display', 'none');
			$("#paisDiv").css('display', '');
			$("#grupoZonaDiv").css('display', 'none');
			$("#zonaDiv").css('display', '');
			$("#iglesiaDiv").css('display', 'none');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
			
		case 'IGLESIA':
			$("#grupoPaisDiv").css('display', 'none');
			$("#paisDiv").css('display', '');
			$("#grupoZonaDiv").css('display', 'none');
			$("#zonaDiv").css('display', '');
			$("#iglesiaDiv").css('display', '');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
			
		default:
			$("#grupoPaisDiv").css('display', 'none');
			$("#paisDiv").css('display', 'none');
			$("#grupoZonaDiv").css('display', 'none');
			$("#zonaDiv").css('display', 'none');
			$("#iglesiaDiv").css('display', 'none');
			$('#usuarioPerfilAlcanceForm').data('bootstrapValidator').resetForm();
			break;
	}
	
});

$('#usuarioPerfilAlcanceForm #tipoAlcance').trigger('change');


$(document).on('change', '#usuarioPerfilAlcanceForm #pais', function() {
	var tipoAlcance = $('#usuarioPerfilAlcanceForm #tipoAlcance').val();
	var pais = $(this).val();
	
	switch(tipoAlcance) {
		case 'GRUPO DE ZONAS':
			$('#usuarioPerfilAlcanceForm #grupoZona').val('');
			$('#usuarioPerfilAlcanceForm #grupoZona').empty();
			$('#usuarioPerfilAlcanceForm #grupoZona').append('<option value="">- SELECCIONAR -</option>');
			
			$.ajax({
				type: "get",
				url: contextPath + 'paises/' + pais + '/grupos/zonas',
				success: function(response) {
					response.data.forEach(function(g, i) {
						$('#usuarioPerfilAlcanceForm #grupoZona').append("<option value='" + g.id + "'> " + g.nombre + " </option>");
					});
				}
			});
			break;
			
		case 'ZONA':
			$('#usuarioPerfilAlcanceForm #zona').val('');
			$('#usuarioPerfilAlcanceForm #zona').empty();
			$('#usuarioPerfilAlcanceForm #zona').append('<option value="">- SELECCIONAR -</option>');
			
			$.ajax({
				type: "get",
				url: contextPath + 'paises/' + pais + '/zonas',
				success: function(response) {
					response.data.forEach(function(g, i) {
						$('#usuarioPerfilAlcanceForm #zona').append("<option value='" + g.id + "'> " + g.nombre + " </option>");
					});
				}
			});
			break;
		default:
			break;
	}
	
});
