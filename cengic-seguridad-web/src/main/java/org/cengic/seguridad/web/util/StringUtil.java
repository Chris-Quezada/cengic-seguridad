package org.cengic.seguridad.web.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * Clase utilitarios para cadenas de texto, numeros y fechas
 * @author malopez
 */
public class StringUtil {
	
	/**
	 * Metodo que retorna <code>true</code> si el Objecto es null 
	 * @param o Objeto a evaluar
	 * @return True o False
	 */
	public static boolean isEmpty(Object o) {
		return (o == null || "".equals(o));
	}

//	/**
//	 * Metodo que retorna <code>true</code> si el texto es null 
//	 * o el texto es vacio
//	 * @param text Texto a evaluar
//	 * @return True o false
//	 */
	public static boolean isEmpty(String text) {
		return text == null || text.trim().length() == 0;
	}
//	
//	/**
//	 * Metodo que retorna <code>true</code> si el Numero es null 
//	 * o el texto es vacio
//	 * @param number Texto a evaluar
//	 * @return True o false
//	 */
//	public static boolean isEmpty(Integer number) {
//		return number == null || number.toString().trim().length() == 0;
//	}
	
	/**
	 * Metodo que convierte un String 'dd/MM/yyyy' a java.util.Date
	 * @param date Texto a convertir
	 * @return java.util.Date convertido
	 * @throws ParseException Error si no se puede convertir
	 */
	public static Date toFormatDateDDMMYYYY(String date) throws ParseException {
		return new SimpleDateFormat("dd/MM/yyyy").parse(date);
	}
	
	/**
	 * Metodo que convierte un String 'dd-MM-yyyy' a java.util.Date
	 * @param date Texto a convertir
	 * @return java.util.Date convertido
	 * @throws ParseException Error si no se puede convertir
	 */
	public static Date toFormatDateDDMMYYYYDash(String date) throws ParseException {
		return new SimpleDateFormat("dd-MM-yyyy").parse(date);
	}
	
	/**
	 * Metodo para convertir una cadena de texto en listado separado por
	 * comas, a un listado de cadenas
	 * @param str Cadena de texto a convertir
	 * @return java.util.List generado desde una cadena
	 */
	public static List<?> stringToList(String str) {
		return Arrays.asList(str.split("\\s*,\\s*"));
	}
	
	/**
	 * Metodo para convertir un listado en una cadena de texto
	 * separado por comas
	 * @param list Listado a convertir
	 * @return String generado desde un listado
	 */
	public static String listToString(List<?> list) {
		String strList = list.toString();
		return strList.substring(1, strList.length() - 1).replace(",", ",");
	}
	
	/**
	 * Metodo que retorna el mes en letras, desde un numero
	 * @param mes Numero de mes
	 * @return String del mes en letras
	 */
	public static String nombreMes(Integer mes) {
		String ret = "";
		switch (mes) {
		case 1:
			ret = "ENERO";
			break;
		case 2:
			ret = "FEBRERO";
			break;
		case 3:
			ret = "MARZO";
			break;
		case 4:
			ret = "ABRIL";
			break;
		case 5:
			ret = "MAYO";
			break;
		case 6:
			ret = "JUNIO";
			break;
		case 7:
			ret = "JULIO";
			break;
		case 8:
			ret = "AGOSTO";
			break;
		case 9:
			ret = "SEPTIEMBRE";
			break;
		case 10:
			ret = "OCTUBRE";
			break;
		case 11:
			ret = "NOVIEMBRE";
			break;
		case 12:
			ret = "DICIEMBRE";
			break;
		default:
			break;
		}
		return ret;
	}
	
	/**
	 * Metodo que retorna el nombre de la moneda por su
	 * letra inicial
	 * @param moneda String de la letra inicial de la moneda
	 * @return String del nombre de la moneda
	 */
	public static String nombreMoneda(String moneda) {
		String ret = "";
		switch (moneda) {
		case "S":
			ret = "SOLES";
			break;
		case "D":
			ret = "DÓLARES";
			break;
		case "E":
			ret = "EUROS";
			break;
		}
		return ret;
	}
	
	/**
	 * Metodo que retorna el simbolo de la moneda por su
	 * letra inicial
	 * @param moneda String de la letra inicial de la moneda
	 * @return String del simbolo de la moneda
	 */
	public static String simboloMoneda(String moneda) {
		String ret = "";
		switch (moneda) {
		case "S":
			ret = "S/";
			break;
		case "D":
			ret = "$";
			break;
		case "E":
			ret = "€";
			break;
		}
		return ret;
	}
	
}
