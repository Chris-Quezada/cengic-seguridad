modulosModalAgregarTableSettings();

function modulosModalAgregarTableSettings() {
	$('#moduloModalAgregar #modulosModalAgregarTable').DataTable({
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
		'serverSide' : true,
		"processing": true,
		"pageLength": 20,
		'ajax' : {
			url : contextPath + 'modulos/list/ajax',
			type : 'post',
		    data : function(d) {
		    	d.filNombre = $("#filNombre").val();
		    	d.filDescripcion = $("#filDescripcion").val();
		    }
		},
		"columns": [
			{
				"title" : "Opciones", 
				"class" : '',
				"width" : "160px",
				"orderable" : false,
				"data" : null,
				"render" : function (data, type, row) {
					return '<button class="agregarModuloButton btn btn-success btn-xs" data-id="'+data.id+'" data-nombre="'+data.nombre+'"><i class="fas fa-check"></i> Agregar</button>';
				}
			},
			{ "title" : "Nombre", "width" : "150px", "data": "nombre" },
			{ "title" : "Descripci&oacute;n", "width" : "200px", "data": "descripcion" },
		],
		'order' : [1, 'asc']
	});
	
	$("#moduloModalAgregar #filButtonModalModulos").click(function() {
		$('#modulosModalAgregarTable').DataTable().ajax.reload();
	});
	
}
