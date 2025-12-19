package org.cengic.seguridad.core.beans;

public class UsuarioModulo extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	private Usuario usuario;
	private Modulo modulo;
	private Rol rol;
	
	public UsuarioModulo() {
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Modulo getModulo() {
		return modulo;
	}

	public void setModulo(Modulo modulo) {
		this.modulo = modulo;
	}

	public Rol getRol() {
		if (rol == null) {
			rol = new Rol();
		}
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}
	
}
