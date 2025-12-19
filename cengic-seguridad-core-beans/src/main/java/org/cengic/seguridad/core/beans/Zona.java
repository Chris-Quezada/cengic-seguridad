package org.cengic.seguridad.core.beans;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class Zona extends GenericObject {

	private static final long serialVersionUID = 1L;
	
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date fechaFundacion;
	private Integer numero;
	private String nombre;
	//private Persona pastor;
	//private Cargo cargo;
	//private Congregacion iglesiaSede;
	private Pais pais;
	
	// filtros
	private Grupo grupoPaisAlcance;
	private Pais paisAlcance;
	private Grupo grupoZonaAlcance;
	private Zona zonaAlcance;
	
	public Zona() {
	}

	public Zona(Integer id) {
		super(id);
	}

	public Zona(Integer id, String nombre) {
		super(id);
		this.nombre = nombre;
	}

	public Date getFechaFundacion() {
		return fechaFundacion;
	}

	public void setFechaFundacion(Date fechaFundacion) {
		this.fechaFundacion = fechaFundacion;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public Grupo getGrupoPaisAlcance() {
		return grupoPaisAlcance;
	}

	public void setGrupoPaisAlcance(Grupo grupoPaisAlcance) {
		this.grupoPaisAlcance = grupoPaisAlcance;
	}

	public Pais getPais() {
		if (pais == null) {
			pais = new Pais();
		}
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public Zona getZonaAlcance() {
		return zonaAlcance;
	}

	public void setZonaAlcance(Zona zonaAlcance) {
		this.zonaAlcance = zonaAlcance;
	}

}
