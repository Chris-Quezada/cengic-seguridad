package org.cengic.seguridad.core.beans;

import java.util.Date;
import java.util.List;

public class Usuario extends GenericObject {

	private static final long serialVersionUID = 1L;

	private String foto;
	private String nombres;
	private String apellidos;
	private String usuario;
	private String contrasena;
	private String confirmarContrasena;
	private String celular;
	private String email;
	private String idioma;
	private boolean activo;
	private boolean expirado;
	private boolean bloqueado;
	private boolean contrasenaExpirada;
	private String token;
	private Date ultimoAcceso;
	private Pais pais;

	private String tipoAlcance;
	private Grupo grupoPaisAlcance;
	private Pais paisAlcance;
	private Grupo grupoZonaAlcance;
	private Zona zonaAlcance;
	private String alcanceTexto;
	private Congregacion congregacionAlcance;

	private List<Modulo> modulos;
	private Rol rol;
	private List<Permiso> permisos;
	private List<String> permisosString;

	public Usuario() {
	}

	public Usuario(Integer id) {
		super(id);
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	public boolean isExpirado() {
		return expirado;
	}

	public void setExpirado(boolean expirado) {
		this.expirado = expirado;
	}

	public boolean isBloqueado() {
		return bloqueado;
	}

	public void setBloqueado(boolean bloqueado) {
		this.bloqueado = bloqueado;
	}

	public boolean isContrasenaExpirada() {
		return contrasenaExpirada;
	}

	public void setContrasenaExpirada(boolean contrasenaExpirada) {
		this.contrasenaExpirada = contrasenaExpirada;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Date getUltimoAcceso() {
		return ultimoAcceso;
	}

	public void setUltimoAcceso(Date ultimoAcceso) {
		this.ultimoAcceso = ultimoAcceso;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public String getTipoAlcance() {
		return tipoAlcance;
	}

	public void setTipoAlcance(String tipoAlcance) {
		this.tipoAlcance = tipoAlcance;
	}

	public Grupo getGrupoPaisAlcance() {
		if (grupoPaisAlcance == null) {
			grupoPaisAlcance = new Grupo();
		}
		return grupoPaisAlcance;
	}

	public void setGrupoPaisAlcance(Grupo grupoPaisAlcance) {
		this.grupoPaisAlcance = grupoPaisAlcance;
	}

	public Pais getPaisAlcance() {
		if (paisAlcance == null) {
			paisAlcance = new Pais();
		}
		return paisAlcance;
	}

	public void setPaisAlcance(Pais paisAlcance) {
		this.paisAlcance = paisAlcance;
	}

	public Grupo getGrupoZonaAlcance() {
		if (grupoZonaAlcance == null) {
			grupoZonaAlcance = new Grupo();
		}
		return grupoZonaAlcance;
	}

	public void setGrupoZonaAlcance(Grupo grupoZonaAlcance) {
		this.grupoZonaAlcance = grupoZonaAlcance;
	}

	public Zona getZonaAlcance() {
		if (zonaAlcance == null) {
			zonaAlcance = new Zona();
		}
		return zonaAlcance;
	}

	public void setZonaAlcance(Zona zonaAlcance) {
		this.zonaAlcance = zonaAlcance;
	}

	public Congregacion getCongregacionAlcance() {

		if (congregacionAlcance == null) {
			congregacionAlcance = new Congregacion();
		}
		return congregacionAlcance;

	}

	public void setCongregacionAlcance(Congregacion congregacionAlcance) {
		this.congregacionAlcance = congregacionAlcance;
	}

	public List<Modulo> getModulos() {
		return modulos;
	}

	public void setModulos(List<Modulo> modulos) {
		this.modulos = modulos;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public List<Permiso> getPermisos() {
		return permisos;
	}

	public void setPermisos(List<Permiso> permisos) {
		this.permisos = permisos;
	}

	public List<String> getPermisosString() {
		return permisosString;
	}

	public void setPermisosString(List<String> permisosString) {
		this.permisosString = permisosString;
	}

	public String getAlcanceTexto() {
		return alcanceTexto;
	}

	public void setAlcanceTexto(String alcanceTexto) {
		this.alcanceTexto = alcanceTexto;
	}

	public String getConfirmarContrasena() {
		return confirmarContrasena;
	}

	public void setConfirmarContrasena(String confirmarContrasena) {
		this.confirmarContrasena = confirmarContrasena;
	}

}
