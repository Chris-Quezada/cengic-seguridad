var contextPath = $("#contextPath").attr("href");

$('body').tooltip({selector: '[rel="tooltip"]'});

var optionsPDFObject = {
	id: 'previewPDF',
	fallbackLink: '<p>El archivo no se puede previsualizar. Clic en descargar para obtenerlo.</p>',
	//forcePDFJS: true,
	//PDFJS_URL: "js/pdfjs/web/viewer.html"
};

$(document).ready(function() {
	$(document).on('hidden.bs.modal', '.modal', function () {
		$('.modal:visible').length && $(document.body).addClass('modal-open');
	});
});

//FUNCION PARA CAMBIAR A MAYUSCULAS LOS INPUTS
main.toUpperCaseInputs = function () { 
	$('input[type=text], input[type=hidden], textarea').val (function () {
	    return this.value.toUpperCase().trim();
	});
}

//FUNCION PARA DAR FORMATO TIPO DD/MM/YYYY A UN OBJETO
main.toFormatDateDDMMYYYY = function(dateFormat) {
	if ($.trim(dateFormat).length > 0) {
		var date = new Date(dateFormat);
		var day = padString(date.getDate());
		var month = padString((date.getMonth() + 1));
		var year = padString(date.getFullYear());
		return day + "/" + month + "/" + year;
	} else {
		return "";
	}
}

//FUNCION PARA DAR FORMATO TIPO HH:MM A UN OBJETO
main.toFormatTimeHHMM = function(timeFormat) {
	if ($.trim(timeFormat).length > 0) {
		var date = new Date(timeFormat);
		var hour = padString(date.getHours());
		var minutes = padString(date.getMinutes());
		var seconds = padString(date.getSeconds());
		return hour + ":" + minutes;
	} else {
		return "";
	}
}

//FUNCION PARA DEVOLVER UN MES EN ESPAÑOL DE ACUERDO A SU NUMERO DE MES
main.toMonthNameES = function(monthNumber) {
	var monthName = "";
	switch (monthNumber) {
	case 1:
		monthName = "ENERO";
		break;
	case 2:
		monthName = "FEBRERO";
		break;
	case 3:
		monthName = "MARZO";
		break;
	case 4:
		monthName = "ABRIL";
		break;
	case 5:
		monthName = "MAYO";
		break;
	case 6:
		monthName = "JUNIO";
		break;
	case 7:
		monthName = "JULIO";
		break;
	case 8:
		monthName = "AGOSTO";
		break;
	case 9:
		monthName = "SEPTIEMBRE";
		break;
	case 10:
		monthName = "OCTUBRE";
		break;
	case 11:
		monthName = "NOVIEMBRE";
		break;
	case 12:
		monthName = "DICIEMBRE";
		break;
	default:
		monthName = "";
		break;
	}
	return monthName;
}

// FUNCTION PARA ANTEPONER CERO A NUMEROS MENORES DE 10
function padString(string) {
	string = $.trim(string);
	return (string < 10) ? "0" + string : "" + string;
}

// FUNCION PARA CONVERTIR TEXTO A SLUG (TEXTO TIPO URL SEPARADO POR GUIONES Y OTROS)
main.textToSlug = function textToSlug(str) {
	str = str.replace(/^\s+|\s+$/g, ''); // trim
	str = str.toLowerCase();
	  
	// remove accents, swap ñ for n, etc
	var from = "ÁÄÂÀÃÅČÇĆĎÉĚËÈÊẼĔȆÍÌÎÏŇÑÓÖÒÔÕØŘŔŠŤÚŮÜÙÛÝŸŽáäâàãåčçćďéěëèêẽĕȇíìîïňñóöòôõøðřŕšťúůüùûýÿžþÞĐđßÆa·/_,:;";
	var to   = "AAAAAACCCDEEEEEEEEIIIINNOOOOOORRSTUUUUUYYZaaaaaacccdeeeeeeeeiiiinnooooooorrstuuuuuyyzbBDdBAa------";
	for (var i=0, l=from.length ; i<l ; i++) {
		str = str.replace(new RegExp(from.charAt(i), 'g'), to.charAt(i));
	}

	str = str.replace(/[^a-z0-9 -]/g, '') // remove invalid chars
		.replace(/\s+/g, '-') // collapse whitespace and replace by -
		.replace(/-+/g, '-'); // collapse dashes

	return str;
}
