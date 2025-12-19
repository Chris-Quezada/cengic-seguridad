package org.cengic.seguridad.web.controller.helper;

import java.util.List;

public class JsonResponse {

	private List<Object> contenido;
	private Integer totalElementos;
	private Integer totalPaginas;
	private boolean ultimo;
	private Integer tamanio;
	private Integer numero;
	private boolean primero;
	private Integer numeroElementos;
	
	public JsonResponse() {
	}

	public List<Object> getContenido() {
		return contenido;
	}

	public void setContenido(List<Object> contenido) {
		this.contenido = contenido;
	}

	public Integer getTotalElementos() {
		return totalElementos;
	}

	public void setTotalElementos(Integer totalElementos) {
		this.totalElementos = totalElementos;
	}

	public Integer getTotalPaginas() {
		return totalPaginas;
	}

	public void setTotalPaginas(Integer totalPaginas) {
		this.totalPaginas = totalPaginas;
	}

	public boolean isUltimo() {
		return ultimo;
	}

	public void setUltimo(boolean ultimo) {
		this.ultimo = ultimo;
	}

	public Integer getTamanio() {
		return tamanio;
	}

	public void setTamanio(Integer tamanio) {
		this.tamanio = tamanio;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public boolean isPrimero() {
		return primero;
	}

	public void setPrimero(boolean primero) {
		this.primero = primero;
	}

	public Integer getNumeroElementos() {
		return numeroElementos;
	}

	public void setNumeroElementos(Integer numeroElementos) {
		this.numeroElementos = numeroElementos;
	}

	@Override
	public String toString() {
		return "JsonResult [contenido=" + contenido + ", totalElementos=" + totalElementos + ", totalPaginas="
				+ totalPaginas + ", ultimo=" + ultimo + ", tamanio=" + tamanio + ", numero=" + numero + ", primero="
				+ primero + ", numeroElementos=" + numeroElementos + "]";
	}
	
}
