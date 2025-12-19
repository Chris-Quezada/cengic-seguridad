package org.cengic.seguridad.core.beans;

public class Pais extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private String codigo;
	private String nombre;
	private String nombreIngles;
	private boolean tieneNombreIngles;
	
	public Pais() {
	}
	
	public Pais(String codigo) {
		this.codigo = codigo;
	}

    public Pais(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombreIngles() {
		return nombreIngles;
	}

	public void setNombreIngles(String nombreIngles) {
		this.nombreIngles = nombreIngles;
	}

	public boolean isTieneNombreIngles() {
		return tieneNombreIngles;
	}

	public void setTieneNombreIngles(boolean tieneNombreIngles) {
		this.tieneNombreIngles = tieneNombreIngles;
	}
	
}
