package org.cengic.seguridad.core.beans;

public class Rol extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private String nombre;
	private String descripcion;
	private Modulo modulo;
	
	public Rol() {
	}
	
	public Rol(Integer id) {
		super(id);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Modulo getModulo() {
		return modulo;
	}

	public void setModulo(Modulo modulo) {
		this.modulo = modulo;
	}

}
