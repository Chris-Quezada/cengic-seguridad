package org.cengic.seguridad.core.beans;

public class Resumen {

	private Integer modulos;
	private Integer roles;
	private Integer usuarios;
	private Integer permisos;
	
	public Resumen() {
	}

	public Integer getModulos() {
		return modulos;
	}

	public void setModulos(Integer modulos) {
		this.modulos = modulos;
	}

	public Integer getRoles() {
		return roles;
	}

	public void setRoles(Integer roles) {
		this.roles = roles;
	}

	public Integer getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(Integer usuarios) {
		this.usuarios = usuarios;
	}

	public Integer getPermisos() {
		return permisos;
	}

	public void setPermisos(Integer permisos) {
		this.permisos = permisos;
	}

	@Override
	public String toString() {
		return "Resumen [modulos=" + modulos + ", roles=" + roles + ", usuarios=" + usuarios + ", permisos=" + permisos
				+ "]";
	}
	
}
