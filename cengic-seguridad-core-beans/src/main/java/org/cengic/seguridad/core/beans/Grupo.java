package org.cengic.seguridad.core.beans;

public class Grupo extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private String nombre;
	private String tipo;
	private Pais pais;
	
	public Grupo() {
	}
	
	public Grupo(Integer id) {
		super(id);
	}

	public Grupo(Integer id, String nombre) {
		super(id);
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

}
