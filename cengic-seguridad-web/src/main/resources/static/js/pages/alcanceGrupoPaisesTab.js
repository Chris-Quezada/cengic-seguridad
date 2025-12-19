$(document).on('click', '#grupoPaisesForm #grupoPaisesTable tbody tr', function() {
	// unselect
	if ($(this).hasClass('selected')) {
		$(this).removeClass('selected');
		
		$('#paisesForm #grupoId').val('');
	} 
	// select
	else {
		grupoPaisesTable.$('tr.selected').removeClass('selected');
		$(this).addClass('selected');
		
		var data = grupoPaisesTable.row(this).data();
		$('#paisesForm #grupoId').val(data.id);
	}
	
	$('#paisesForm #paisesTable').DataTable().ajax.reload();
});


$(document).on('click', '#grupoPaisesForm #agregarGrupoPaisButton', function() {
	$.ajax({
		type: 'get',
		url: contextPath + 'grupo-paises/-1',
		success: function(response) {
			$('#grupoPaisModal').replaceWith(response);
			grupoPaisFormSettings();
		},
		complete: function(response) {
			$('#grupoPaisModal #grupoPaisModalTitle').text('Agregar Grupo de Pa\u00CDses');
			$('#grupoPaisModal').modal('show');
		}
	});
});


$(document).on('click', '#grupoPaisesForm #grupoPaisesTable tbody .editarGrupoPaisButton', function() {
	var data = grupoPaisesTable.row($(this).parents('tr')).data();
	$.ajax({
		type: 'get',
		url: contextPath + 'grupo-paises/' + data.id,
		success: function(response) {
			$('#grupoPaisModal').replaceWith(response);
			grupoPaisFormSettings();
		},
		complete: function(response) {
			$('#grupoPaisModal #grupoModalTitle').text('Editar Grupo de Pa\u00CDses');
			$('#grupoPaisModal').modal('show');
		}
	});
});


$(document).on('click', '#grupoPaisesForm #grupoPaisesTable tbody .eliminarGrupoPaisButton', function() {
	var data = grupoPaisesTable.row($(this).parents('tr')).data();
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
            			  $('#grupoPaisesForm #grupoPaisesTable').DataTable().ajax.reload();
            			  $('#paisesForm #grupoId').val('');
            			  $('#paisesForm #paisesTable').DataTable().ajax.reload();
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


$(document).on('click', '#paisesForm #paisesTable tbody .eliminarPaisButton', function() {
	var data = paisesTable.row($(this).parents('tr')).data();
	var grupoId = $('#paisesForm #grupoId').val();
	swal({
        title: "Eliminar",
        text: '\u00BFEst\u00E1 seguro de eliminar el Pa\u00EDs "' + data.nombre + '"?',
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
            	  url : contextPath + 'grupo-paises/eliminar?grupoId=' + grupoId + '&paisCodigo=' + data.codigo,
            	  success : function(response) {
            		  if (response.status == 'SUCCESS') {
            			  swal({
            				  title : "&Eacute;xito",
            				  text: response.message,
            				  type : "success",
            				  timer : 3000,
            				  confirmButtonText : "Aceptar"
            			  }).catch(swal.noop);
            			  $('#paisesForm #paisesTable').DataTable().ajax.reload();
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


$(document).on('click', '#paisesForm #agregarPaisButton', function() {
	var pais = $('#paisesForm #pais').val();
	var grupoId = $('#paisesForm #grupoId').val();
	
	if ($.trim(grupoId).length == 0) {
		$.smallBox({
			title : "Error",
			content : "Para agregar un Pa&iacute;s, debe seleccionar un Grupo de Pa&iacute;ses",
			color : "#C46A69",
			iconSmall : "fas fa-exclamation-triangle",
			timeout : 3000
		});
	} else if ($.trim(pais).length == 0) {
		$.smallBox({
			title : "Error",
			content : "Seleccionar Pa&iacute;s",
			color : "#C46A69",
			iconSmall : "fas fa-exclamation-triangle",
			timeout : 3000
		});
	} else {
		$.ajax({
			type: 'post',
			url: contextPath + 'grupo-paises/agregar?grupoId=' + grupoId + '&paisCodigo=' + pais,
			success: function(response) {
				if (response.status == 'SUCCESS') {
					$.smallBox({
						title : "Exito",
						content : response.message,
						color : "#739E73",
						iconSmall : "fas fa-check",
						timeout : 3000
					});
					$('#paisesForm #paisesTable').DataTable().ajax.reload();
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



grupoPaisFormSettings();

function grupoPaisFormSettings() {
	$("#grupoPaisForm").bootstrapValidator({
		feedbackIcons : {
			valid : 'glyphicon glyphicon-ok',
			invalid : 'glyphicon glyphicon-remove',
			validating : 'glyphicon glyphicon-refresh'
		},
		excluded: false,
		fields : {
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
			url : contextPath + 'grupo-paises/guardar',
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
					$('#grupoPaisesForm #grupoPaisesTable').DataTable().ajax.reload();
					$("#grupoPaisModal").modal("hide");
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




