package org.cengic.seguridad.core.beans;

public class Modulo extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private String nombre;
	private String descripcion;
	private String icono;
	private String color;
	
	
	public Modulo() {
	}
	
	public Modulo(Integer id) {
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

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
}
