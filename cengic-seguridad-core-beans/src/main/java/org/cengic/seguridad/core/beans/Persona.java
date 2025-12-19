package org.cengic.seguridad.core.beans;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class Persona extends GenericObject {

	private static final long serialVersionUID = 1L;

	private String codigo;
	private Integer numero;
	private String documentoPrincipal;
	private String nombres;
	private String apellidos;
	private String sexo;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaNacimiento;
	private Pais paisNacimiento;
	private String direccionActual;
	private Pais paisActual;
	private String email;
	private String estadoCivil;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaMatrimonioCivil;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaMatrimonioReligioso;
	public String dni;
	public String lugarNacimiento;
	private Persona conyuge;

	private Pais pais;
	private Zona zona;
	private Congregacion iglesia;
	private String denominacionBautizo;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaConversion;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaAfiliacion;
	private String iglesiaConversion;
	private String lugarConversion;
	private String denominacionAnterior;
	private Congregacion iglesiaRecibioDoctrina;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaBautismoAgua;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private String lugarBautismoAgua;
	private boolean tieneBautismoEspirituSanto;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaBautismoEspirituSanto;
	private String lugarBautismoEspirituSanto;
	private Integer solicitudId;

	// filtros
	private Grupo grupoPaisAlcance;
	private Pais paisAlcance;
	private Grupo grupoZonaAlcance;
	private Zona zonaAlcance;

	public Persona() {
	}

	public Persona(Integer id) {
		super(id);
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getDocumentoPrincipal() {
		return documentoPrincipal;
	}

	public void setDocumentoPrincipal(String documentoPrincipal) {
		this.documentoPrincipal = documentoPrincipal;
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

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Pais getPaisNacimiento() {
		return paisNacimiento;
	}

	public void setPaisNacimiento(Pais paisNacimiento) {
		this.paisNacimiento = paisNacimiento;
	}

	public String getDireccionActual() {
		return direccionActual;
	}

	public void setDireccionActual(String direccionActual) {
		this.direccionActual = direccionActual;
	}

	public Pais getPaisActual() {
		return paisActual;
	}

	public void setPaisActual(Pais paisActual) {
		this.paisActual = paisActual;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public Date getFechaMatrimonioCivil() {
		return fechaMatrimonioCivil;
	}

	public void setFechaMatrimonioCivil(Date fechaMatrimonioCivil) {
		this.fechaMatrimonioCivil = fechaMatrimonioCivil;
	}

	public Date getFechaMatrimonioReligioso() {
		return fechaMatrimonioReligioso;
	}

	public void setFechaMatrimonioReligioso(Date fechaMatrimonioReligioso) {
		this.fechaMatrimonioReligioso = fechaMatrimonioReligioso;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getLugarNacimiento() {
		return lugarNacimiento;
	}

	public void setLugarNacimiento(String lugarNacimiento) {
		this.lugarNacimiento = lugarNacimiento;
	}

	public Persona getConyuge() {
		return conyuge;
	}

	public void setConyuge(Persona conyuge) {
		this.conyuge = conyuge;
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

	public Congregacion getIglesia() {
		return iglesia;
	}

	public void setIglesia(Congregacion iglesia) {
		this.iglesia = iglesia;
	}

	public String getDenominacionBautizo() {
		return denominacionBautizo;
	}

	public void setDenominacionBautizo(String denominacionBautizo) {
		this.denominacionBautizo = denominacionBautizo;
	}

	public Date getFechaConversion() {
		return fechaConversion;
	}

	public void setFechaConversion(Date fechaConversion) {
		this.fechaConversion = fechaConversion;
	}

	public Date getFechaAfiliacion() {
		return fechaAfiliacion;
	}

	public void setFechaAfiliacion(Date fechaAfiliacion) {
		this.fechaAfiliacion = fechaAfiliacion;
	}

	public String getIglesiaConversion() {
		return iglesiaConversion;
	}

	public void setIglesiaConversion(String iglesiaConversion) {
		this.iglesiaConversion = iglesiaConversion;
	}

	public String getLugarConversion() {
		return lugarConversion;
	}

	public void setLugarConversion(String lugarConversion) {
		this.lugarConversion = lugarConversion;
	}

	public String getDenominacionAnterior() {
		return denominacionAnterior;
	}

	public void setDenominacionAnterior(String denominacionAnterior) {
		this.denominacionAnterior = denominacionAnterior;
	}

	public Congregacion getIglesiaRecibioDoctrina() {
		return iglesiaRecibioDoctrina;
	}

	public void setIglesiaRecibioDoctrina(Congregacion iglesiaRecibioDoctrina) {
		this.iglesiaRecibioDoctrina = iglesiaRecibioDoctrina;
	}

	public Date getFechaBautismoAgua() {
		return fechaBautismoAgua;
	}

	public void setFechaBautismoAgua(Date fechaBautismoAgua) {
		this.fechaBautismoAgua = fechaBautismoAgua;
	}

	public String getLugarBautismoAgua() {
		return lugarBautismoAgua;
	}

	public void setLugarBautismoAgua(String lugarBautismoAgua) {
		this.lugarBautismoAgua = lugarBautismoAgua;
	}

	public boolean isTieneBautismoEspirituSanto() {
		return tieneBautismoEspirituSanto;
	}

	public void setTieneBautismoEspirituSanto(boolean tieneBautismoEspirituSanto) {
		this.tieneBautismoEspirituSanto = tieneBautismoEspirituSanto;
	}

	public Date getFechaBautismoEspirituSanto() {
		return fechaBautismoEspirituSanto;
	}

	public void setFechaBautismoEspirituSanto(Date fechaBautismoEspirituSanto) {
		this.fechaBautismoEspirituSanto = fechaBautismoEspirituSanto;
	}

	public String getLugarBautismoEspirituSanto() {
		return lugarBautismoEspirituSanto;
	}

	public void setLugarBautismoEspirituSanto(String lugarBautismoEspirituSanto) {
		this.lugarBautismoEspirituSanto = lugarBautismoEspirituSanto;
	}

	public Integer getSolicitudId() {
		return solicitudId;
	}

	public void setSolicitudId(Integer solicitudId) {
		this.solicitudId = solicitudId;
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

}
