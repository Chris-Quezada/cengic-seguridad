package org.cengic.seguridad.core.beans;

public class UsuarioPermiso extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private Modulo modulo;
	private Permiso permiso;
	private Usuario usuario;
	
	public UsuarioPermiso() {
	}

	public Modulo getModulo() {
		return modulo;
	}

	public void setModulo(Modulo modulo) {
		this.modulo = modulo;
	}

	public Permiso getPermiso() {
		return permiso;
	}

	public void setPermiso(Permiso permiso) {
		this.permiso = permiso;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
}
