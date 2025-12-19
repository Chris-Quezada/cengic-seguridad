$(document).ready(function() {
	
	$('#tramitesTable').DataTable({
		"sDom": "<'dt-toolbar no-padding'>"+
				"t"+
				"r"+
				"<'dt-toolbar-footer'<'col-sm-6 col-xs-12 hidden-xs'i><'col-xs-12 col-sm-6'p>>",
		"oLanguage": {
		    "sSearch": '<span class="input-group-addon"><i class="glyphicon glyphicon-search"></i></span>',
		    "sEmptyTable": "No hay datos que mostrar.",
		    "sProcessing": "Procesando...",
		    "sLengthMenu": "Mostrar _MENU_ registros",
		    "sZeroRecords": "No se encontraron resultados",
		    "sInfo": "Mostrando del _START_ al _END_ de _TOTAL_ registros",
		    "sInfoEmpty":      "Mostrando del 0 al 0 de 0 registros",
		    "sLoadingRecords": "Cargando...",
		    "oPaginate": {
		        "sFirst":    "Primero",
		        "sLast":     "Último",
		        "sNext":     "Siguiente",
		        "sPrevious": "Anterior"
		    }
		},
		'scrollX' : true,
		"pageLength": 20,
		'ajax' : {
			url : contextPath + 'inicio/propiedades/tramites/por-vencer/list/ajax',
			type : 'post',
	        data : function(d) {
	        }
		},
		"columns": [
			{ "title" : "C&oacute;digo", "width": "50px", "data": "id"},
			{ 
				"title" : "Fecha Recibido", 
				"width" : "100px", 
				"data" : null,
				"render" : function(data, type, row) {
					return main.toFormatDateDDMMYYYY(data.fechaRecibido);
				}
			},
			{ 
				"title" : "Vence el",
				"width" : "80px", 
				"data" : null,
				"render" : function(data, type, row) {
					return main.toFormatDateDDMMYYYY(data.fechaVencimiento);
				}
			},
			{ "class": "text-pre", "title" : "Observaciones", "width" : "300px", "data": "observaciones" },
			{ 
				"title" : "Propiedad", 
				"width" : "80px", 
				"data": null,
				"render": function(data, type, row) {
					return '<a href="'+contextPath+'propiedades/perfil/'+data.propiedad.id+'" target="_blank">'+
								data.propiedad.id+
								' <i class="fas fa-external-link-alt"></i>'+
							'</a>';
				}
			},
			{ 
				"title" : "Quedan", 
				"width" : "50px", 
				"data": null,
				"render": function(data, type, row) {
					return data.quedan + " d&iacute;a(s)";
				}
			},
	    ],
		'order' : [2, 'desc']
	});
	
	$("#filButtonTramites").click(function() {
		$('#tramitesTable').DataTable().ajax.reload();
	});
	
});