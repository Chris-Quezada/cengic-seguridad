package org.cengic.seguridad.core.beans;

public class Departamento extends GenericObject{
	
private static final long serialVersionUID = 1L;
	
	private String nombre;
	private Pais pais;
	
	public Departamento() {
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

}
