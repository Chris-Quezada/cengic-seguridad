package org.cengic.seguridad.core.beans;

import java.io.Serializable;
import java.util.Date;

public class UsuarioSesion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Integer id;
	private String navegador;
	private String ip;
	private Date fecha;
	private Usuario usuario;
	private String modulo;
	
	public UsuarioSesion() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNavegador() {
		return navegador;
	}

	public void setNavegador(String navegador) {
		this.navegador = navegador;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getModulo() {
		return modulo;
	}

	public void setModulo(String modulo) {
		this.modulo = modulo;
	}

}
