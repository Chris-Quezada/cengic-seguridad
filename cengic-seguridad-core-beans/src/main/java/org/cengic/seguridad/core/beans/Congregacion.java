package org.cengic.seguridad.core.beans;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

public class Congregacion extends GenericObject {

	private static final long serialVersionUID = 1L;

	private String codigo;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaApertura;
	private String nombre;
	private Pais pais;
	private Zona zona;
	private Congregacion iglesiaResponsable;
	private Persona presbitero;
	private Persona pastor;

	private String situacionTemplo;
	private String monedaAlquilerTemplo;
	private Double precioAlquilerTemplo;
	private String situacionCasaPastoral;
	private String monedaAlquilerCasaPastoral;
	private Double precioAlquilerCasaPastoral;

	private String direccion;
	private String referencia;
	private Departamento departamento;
	private Double latitud;
	private Double longitud;
	private Double altitud;
	private Double area;
	private Integer cantidadPoblacion;
	private boolean centroPoblado;
	private String categorizacion;
	private String descripcionLugar;

	private boolean hayBethelTV;
	private String descripcionTV;
	private boolean hayBethelRadio;
	private String descripcionRadio;

	private boolean tieneFacebook;
	private String nombreEnFacebook;
	private String usuarioEnFacebook;

	private boolean tieneYoutube;
	private String nombreEnYoutube;
	private String usuarioEnYoutube;

	private boolean tieneInstagram;
	private String nombreEnInstagram;
	private String usuarioEnInstagram;

	private boolean tieneTwitter;
	private String nombreEnTwitter;
	private String usuarioEnTwitter;

	private String nombreContactoPrincipal;
	private String telefonoContactoPrincipal;
	private String emailContactoPrincipal;
	private boolean principalAdministraFacebook;
	private boolean principalAdministraYoutube;
	private boolean principalAdministraInstagram;
	private boolean principalAdministraTwitter;

	private String nombreContactoOpcional;
	private String telefonoContactoOpcional;
	private String emailContactoOpcional;
	private boolean opcionalAdministraFacebook;
	private boolean opcionalAdministraYoutube;
	private boolean opcionalAdministraInstagram;
	private boolean opcionalAdministraTwitter;
	private String observacionesMedios;

	private String texto;

	// filtros
	private Grupo grupoPaisAlcance;
	private Pais paisAlcance;
	private Grupo grupoZonaAlcance;
	private Zona zonaAlcance;

	private Integer distanciaSedePresbiterio;
	private Integer countIglesias;

	private Integer localidadId;
	private String localidad;

	public Congregacion() {
	}

	public Congregacion(Integer id) {
		super(id);
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Date getFechaApertura() {
		return fechaApertura;
	}

	public void setFechaApertura(Date fechaApertura) {
		this.fechaApertura = fechaApertura;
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

	public Zona getZona() {
		return zona;
	}

	public void setZona(Zona zona) {
		this.zona = zona;
	}

	public Congregacion getIglesiaResponsable() {
		return iglesiaResponsable;
	}

	public void setIglesiaResponsable(Congregacion iglesiaResponsable) {
		this.iglesiaResponsable = iglesiaResponsable;
	}

	public String getSituacionTemplo() {
		return situacionTemplo;
	}

	public void setSituacionTemplo(String situacionTemplo) {
		this.situacionTemplo = situacionTemplo;
	}

	public String getMonedaAlquilerTemplo() {
		return monedaAlquilerTemplo;
	}

	public void setMonedaAlquilerTemplo(String monedaAlquilerTemplo) {
		this.monedaAlquilerTemplo = monedaAlquilerTemplo;
	}

	public Double getPrecioAlquilerTemplo() {
		return precioAlquilerTemplo;
	}

	public void setPrecioAlquilerTemplo(Double precioAlquilerTemplo) {
		this.precioAlquilerTemplo = precioAlquilerTemplo;
	}

	public String getSituacionCasaPastoral() {
		return situacionCasaPastoral;
	}

	public void setSituacionCasaPastoral(String situacionCasaPastoral) {
		this.situacionCasaPastoral = situacionCasaPastoral;
	}

	public String getMonedaAlquilerCasaPastoral() {
		return monedaAlquilerCasaPastoral;
	}

	public void setMonedaAlquilerCasaPastoral(String monedaAlquilerCasaPastoral) {
		this.monedaAlquilerCasaPastoral = monedaAlquilerCasaPastoral;
	}

	public Double getPrecioAlquilerCasaPastoral() {
		return precioAlquilerCasaPastoral;
	}

	public void setPrecioAlquilerCasaPastoral(Double precioAlquilerCasaPastoral) {
		this.precioAlquilerCasaPastoral = precioAlquilerCasaPastoral;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public Double getLatitud() {
		return latitud;
	}

	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}

	public Double getLongitud() {
		return longitud;
	}

	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	}

	public Double getAltitud() {
		return altitud;
	}

	public void setAltitud(Double altitud) {
		this.altitud = altitud;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public Integer getCantidadPoblacion() {
		return cantidadPoblacion;
	}

	public void setCantidadPoblacion(Integer cantidadPoblacion) {
		this.cantidadPoblacion = cantidadPoblacion;
	}

	public boolean isCentroPoblado() {
		return centroPoblado;
	}

	public void setCentroPoblado(boolean centroPoblado) {
		this.centroPoblado = centroPoblado;
	}

	public String getCategorizacion() {
		return categorizacion;
	}

	public void setCategorizacion(String categorizacion) {
		this.categorizacion = categorizacion;
	}

	public String getDescripcionLugar() {
		return descripcionLugar;
	}

	public void setDescripcionLugar(String descripcionLugar) {
		this.descripcionLugar = descripcionLugar;
	}

	public boolean isHayBethelTV() {
		return hayBethelTV;
	}

	public void setHayBethelTV(boolean hayBethelTV) {
		this.hayBethelTV = hayBethelTV;
	}

	public String getDescripcionTV() {
		return descripcionTV;
	}

	public void setDescripcionTV(String descripcionTV) {
		this.descripcionTV = descripcionTV;
	}

	public boolean isHayBethelRadio() {
		return hayBethelRadio;
	}

	public void setHayBethelRadio(boolean hayBethelRadio) {
		this.hayBethelRadio = hayBethelRadio;
	}

	public String getDescripcionRadio() {
		return descripcionRadio;
	}

	public void setDescripcionRadio(String descripcionRadio) {
		this.descripcionRadio = descripcionRadio;
	}

	public boolean isTieneFacebook() {
		return tieneFacebook;
	}

	public void setTieneFacebook(boolean tieneFacebook) {
		this.tieneFacebook = tieneFacebook;
	}

	public String getNombreEnFacebook() {
		return nombreEnFacebook;
	}

	public void setNombreEnFacebook(String nombreEnFacebook) {
		this.nombreEnFacebook = nombreEnFacebook;
	}

	public String getUsuarioEnFacebook() {
		return usuarioEnFacebook;
	}

	public void setUsuarioEnFacebook(String usuarioEnFacebook) {
		this.usuarioEnFacebook = usuarioEnFacebook;
	}

	public boolean isTieneYoutube() {
		return tieneYoutube;
	}

	public void setTieneYoutube(boolean tieneYoutube) {
		this.tieneYoutube = tieneYoutube;
	}

	public String getNombreEnYoutube() {
		return nombreEnYoutube;
	}

	public void setNombreEnYoutube(String nombreEnYoutube) {
		this.nombreEnYoutube = nombreEnYoutube;
	}

	public String getUsuarioEnYoutube() {
		return usuarioEnYoutube;
	}

	public void setUsuarioEnYoutube(String usuarioEnYoutube) {
		this.usuarioEnYoutube = usuarioEnYoutube;
	}

	public boolean isTieneInstagram() {
		return tieneInstagram;
	}

	public void setTieneInstagram(boolean tieneInstagram) {
		this.tieneInstagram = tieneInstagram;
	}

	public String getNombreEnInstagram() {
		return nombreEnInstagram;
	}

	public void setNombreEnInstagram(String nombreEnInstagram) {
		this.nombreEnInstagram = nombreEnInstagram;
	}

	public String getUsuarioEnInstagram() {
		return usuarioEnInstagram;
	}

	public void setUsuarioEnInstagram(String usuarioEnInstagram) {
		this.usuarioEnInstagram = usuarioEnInstagram;
	}

	public boolean isTieneTwitter() {
		return tieneTwitter;
	}

	public void setTieneTwitter(boolean tieneTwitter) {
		this.tieneTwitter = tieneTwitter;
	}

	public String getNombreEnTwitter() {
		return nombreEnTwitter;
	}

	public void setNombreEnTwitter(String nombreEnTwitter) {
		this.nombreEnTwitter = nombreEnTwitter;
	}

	public String getUsuarioEnTwitter() {
		return usuarioEnTwitter;
	}

	public void setUsuarioEnTwitter(String usuarioEnTwitter) {
		this.usuarioEnTwitter = usuarioEnTwitter;
	}

	public String getNombreContactoPrincipal() {
		return nombreContactoPrincipal;
	}

	public void setNombreContactoPrincipal(String nombreContactoPrincipal) {
		this.nombreContactoPrincipal = nombreContactoPrincipal;
	}

	public String getTelefonoContactoPrincipal() {
		return telefonoContactoPrincipal;
	}

	public void setTelefonoContactoPrincipal(String telefonoContactoPrincipal) {
		this.telefonoContactoPrincipal = telefonoContactoPrincipal;
	}

	public String getEmailContactoPrincipal() {
		return emailContactoPrincipal;
	}

	public void setEmailContactoPrincipal(String emailContactoPrincipal) {
		this.emailContactoPrincipal = emailContactoPrincipal;
	}

	public boolean isPrincipalAdministraFacebook() {
		return principalAdministraFacebook;
	}

	public void setPrincipalAdministraFacebook(boolean principalAdministraFacebook) {
		this.principalAdministraFacebook = principalAdministraFacebook;
	}

	public boolean isPrincipalAdministraYoutube() {
		return principalAdministraYoutube;
	}

	public void setPrincipalAdministraYoutube(boolean principalAdministraYoutube) {
		this.principalAdministraYoutube = principalAdministraYoutube;
	}

	public boolean isPrincipalAdministraInstagram() {
		return principalAdministraInstagram;
	}

	public void setPrincipalAdministraInstagram(boolean principalAdministraInstagram) {
		this.principalAdministraInstagram = principalAdministraInstagram;
	}

	public boolean isPrincipalAdministraTwitter() {
		return principalAdministraTwitter;
	}

	public void setPrincipalAdministraTwitter(boolean principalAdministraTwitter) {
		this.principalAdministraTwitter = principalAdministraTwitter;
	}

	public String getNombreContactoOpcional() {
		return nombreContactoOpcional;
	}

	public void setNombreContactoOpcional(String nombreContactoOpcional) {
		this.nombreContactoOpcional = nombreContactoOpcional;
	}

	public String getTelefonoContactoOpcional() {
		return telefonoContactoOpcional;
	}

	public void setTelefonoContactoOpcional(String telefonoContactoOpcional) {
		this.telefonoContactoOpcional = telefonoContactoOpcional;
	}

	public String getEmailContactoOpcional() {
		return emailContactoOpcional;
	}

	public void setEmailContactoOpcional(String emailContactoOpcional) {
		this.emailContactoOpcional = emailContactoOpcional;
	}

	public boolean isOpcionalAdministraFacebook() {
		return opcionalAdministraFacebook;
	}

	public void setOpcionalAdministraFacebook(boolean opcionalAdministraFacebook) {
		this.opcionalAdministraFacebook = opcionalAdministraFacebook;
	}

	public boolean isOpcionalAdministraYoutube() {
		return opcionalAdministraYoutube;
	}

	public void setOpcionalAdministraYoutube(boolean opcionalAdministraYoutube) {
		this.opcionalAdministraYoutube = opcionalAdministraYoutube;
	}

	public boolean isOpcionalAdministraInstagram() {
		return opcionalAdministraInstagram;
	}

	public void setOpcionalAdministraInstagram(boolean opcionalAdministraInstagram) {
		this.opcionalAdministraInstagram = opcionalAdministraInstagram;
	}

	public boolean isOpcionalAdministraTwitter() {
		return opcionalAdministraTwitter;
	}

	public void setOpcionalAdministraTwitter(boolean opcionalAdministraTwitter) {
		this.opcionalAdministraTwitter = opcionalAdministraTwitter;
	}

	public String getObservacionesMedios() {
		return observacionesMedios;
	}

	public void setObservacionesMedios(String observacionesMedios) {
		this.observacionesMedios = observacionesMedios;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public Grupo getGrupoPaisAlcance() {
		return grupoPaisAlcance;
	}

	public void setGrupoPaisAlcance(Grupo grupoPaisAlcance) {
		this.grupoPaisAlcance = grupoPaisAlcance;
	}

	public Pais getPaisAlcance() {
		return paisAlcance;
	}

	public void setPaisAlcance(Pais paisAlcance) {
		this.paisAlcance = paisAlcance;
	}

	public Grupo getGrupoZonaAlcance() {
		return grupoZonaAlcance;
	}

	public void setGrupoZonaAlcance(Grupo grupoZonaAlcance) {
		this.grupoZonaAlcance = grupoZonaAlcance;
	}

	public Zona getZonaAlcance() {
		return zonaAlcance;
	}

	public void setZonaAlcance(Zona zonaAlcance) {
		this.zonaAlcance = zonaAlcance;
	}

	public Integer getDistanciaSedePresbiterio() {
		return distanciaSedePresbiterio;
	}

	public void setDistanciaSedePresbiterio(Integer distanciaSedePresbiterio) {
		this.distanciaSedePresbiterio = distanciaSedePresbiterio;
	}

	public Integer getCountIglesias() {
		return countIglesias;
	}

	public void setCountIglesias(Integer countIglesias) {
		this.countIglesias = countIglesias;
	}

	public Persona getPresbitero() {
		return presbitero;
	}

	public void setPresbitero(Persona presbitero) {
		this.presbitero = presbitero;
	}

	public Persona getPastor() {
		return pastor;
	}

	public void setPastor(Persona pastor) {
		this.pastor = pastor;
	}

	public Integer getLocalidadId() {
		return localidadId;
	}

	public void setLocalidadId(Integer localidadId) {
		this.localidadId = localidadId;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public Departamento getDepartamento() {
		return departamento;
	}

	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}

}
