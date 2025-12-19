$(document).on('click', '#grupoZonasForm #grupoZonasTable tbody tr', function() {
	// unselect
	if ($(this).hasClass('selected')) {
		$(this).removeClass('selected');
		$('#zonasForm #grupoId').val('');
		$('#zonasForm #paisNombre').text('(NINGUNO)');
	} 
	// select
	else {
		grupoZonasTable.$('tr.selected').removeClass('selected');
		$(this).addClass('selected');
		
		var data = grupoZonasTable.row(this).data();
		$('#zonasForm #grupoId').val(data.id);
		$('#zonasForm #paisNombre').text(data.pais.nombre + ' - ' + data.nombre);
		
		var $zona = $('#zonasForm #zona');
		$zona.empty();
		$zona.append('<option value="">- SELECCIONAR -</option>');
		$.ajax({
			type: 'get',
			url: contextPath + 'paises/zonas?paisCodigo=' + data.pais.codigo,
			success: function(response) {
				response.data.forEach(function(z, i) {
					$zona.append('<option value="'+z.id+'">'+z.nombre+'</option>');
				});
			}
		});
		
	}
	
	$('#zonasForm #zonasTable').DataTable().ajax.reload();
});


$(document).on('click', '#grupoZonasForm #agregarGrupoZonaButton', function() {
	$.ajax({
		type: 'get',
		url: contextPath + 'grupo-zonas/-1',
		success: function(response) {
			$('#grupoZonaModal').replaceWith(response);
			grupoZonaFormSettings();
		},
		complete: function(response) {
			$('#grupoZonaModal #grupoZonaModalTitle').text('Agregar Grupo de Zonas');
			$('#grupoZonaModal').modal('show');
		}
	});
});


$(document).on('click', '#grupoZonasForm #grupoZonasTable tbody .editarGrupoZonaButton', function() {
	var data = grupoZonasTable.row($(this).parents('tr')).data();
	$.ajax({
		type: 'get',
		url: contextPath + 'grupo-zonas/' + data.id,
		success: function(response) {
			$('#grupoZonaModal').replaceWith(response);
			grupoZonaFormSettings();
		},
		complete: function(response) {
			$('#grupoZonaModal #grupoZonaModalTitle').text('Editar Grupo de Zonas');
			$('#grupoZonaModal').modal('show');
		}
	});
});


$(document).on('click', '#grupoZonasForm #grupoZonasTable tbody .eliminarGrupoZonaButton', function() {
	var data = grupoZonasTable.row($(this).parents('tr')).data();
	swal({
        title: "Eliminar",
        text: '\u00BFEst\u00E1 seguro de eliminar el Grupo "' + data.nombre + '"?',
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
            	  url : contextPath + 'grupos/' + data.id + '/eliminar',
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: response.message,
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $('#grupoZonasForm #grupoZonasTable').DataTable().ajax.reload();
            			  $('#zonasForm #grupoId').val('');
            			  $('#zonasForm #zonasTable').DataTable().ajax.reload();
            		  } else {
            			  swal({
            				  title : "Error",
							   text: response.message,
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
});


$(document).on('click', '#zonasForm #zonasTable tbody .eliminarZonaButton', function() {
	var data = zonasTable.row($(this).parents('tr')).data();
	var grupoId = $('#zonasForm #grupoId').val();
	swal({
        title: "Eliminar",
        text: '\u00BFEst\u00E1 seguro de eliminar el Zona "' + data.nombre + '"?',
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
            	  url : contextPath + 'grupo-zonas/eliminar?grupoId=' + grupoId + '&zonaId=' + data.id,
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: response.message,
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $('#zonasForm #zonasTable').DataTable().ajax.reload();
            		  } else {
            			  swal({
            				  title : "Error",
							   text: response.message,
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
});


$(document).on('change', '#grupoZonasForm #pais', function() {
	$('#grupoZonasForm #grupoZonasTable').DataTable().ajax.reload();
});

$(document).on('click', '#zonasForm #agregarZonaButton', function() {
	var zona = $('#zonasForm #zona').val();
	var grupoId = $('#zonasForm #grupoId').val();
	
	if ($.trim(grupoId).length == 0) {
		$.smallBox({
			title : "Error",
			content : "Para agregar una Zona, debe seleccionar un Grupo de Zonas",
			color : "#C46A69",
			iconSmall : "fas fa-exclamation-triangle",
			timeout : 3000
		});
	} else if ($.trim(zona).length == 0) {
		$.smallBox({
			title : "Error",
			content : "Seleccionar Zona",
			color : "#C46A69",
			iconSmall : "fas fa-exclamation-triangle",
			timeout : 3000
		});
	} else {
		$.ajax({
			type: 'post',
			url: contextPath + 'grupo-zonas/agregar?grupoId=' + grupoId + '&zonaId=' + zona,
			success: function(response) {
				if (response.status == 'SUCCESS') {
					$.smallBox({
						title : "Exito",
						content : response.message,
						color : "#739E73",
						iconSmall : "fas fa-check",
						timeout : 3000
					});
					$('#zonasForm #zonasTable').DataTable().ajax.reload();
				} else {
					$.smallBox({
						title : "Error",
						content : response.message,
						color : "#C46A69",
						iconSmall : "fas fa-exclamation-triangle",
						timeout : 5000
					});
					console.log(response);
				}
			}
		});
	}
});



grupoZonaFormSettings();

function grupoZonaFormSettings() {
	$("#grupoZonaForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		excluded: false,
		fields : {
			'pais.codigo' : {
				validators : {
					notEmpty : {
						message : 'El Pa&iacute;s es obligatorio'
					},
				}
			},
			'nombre' : {
				validators : {
					notEmpty : {
						message : 'El Nombre es obligatorio'
					},
					stringLength : {
						max : 100,
						message : 'El Nombre es m&aacute;ximo 50 caracteres'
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
			url : contextPath + 'grupo-zonas/guardar',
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
					$('#grupoZonasForm #grupoZonasTable').DataTable().ajax.reload();
					$("#grupoZonaModal").modal("hide");
				} else {
					swal({
			            title : "Error",
			            text: response.message,
			            type : "error",
			            confirmButtonText : "Aceptar"
			          }).catch(swal.noop);
					console.log(response);
				}
			}
		});
    });
}




