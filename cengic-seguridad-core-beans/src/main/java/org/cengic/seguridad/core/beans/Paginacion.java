package org.cengic.seguridad.core.beans;

import java.io.Serializable;

public class Paginacion implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer pagina;
	private Integer colOrderBy;
	private String colOrderByDir;
	private Integer pagDesde;
	private Integer cantidadPag;

	public Paginacion() {
	}

	public Integer getPagina() {
		return pagina;
	}

	public void setPagina(Integer pagina) {
		this.pagina = pagina;
	}

	public Integer getColOrderBy() {
		return colOrderBy;
	}

	public void setColOrderBy(Integer colOrderBy) {
		this.colOrderBy = colOrderBy;
	}

	public String getColOrderByDir() {
		return colOrderByDir;
	}

	public void setColOrderByDir(String colOrderByDir) {
		this.colOrderByDir = colOrderByDir;
	}

	public Integer getPagDesde() {
		return pagDesde;
	}

	public void setPagDesde(Integer pagDesde) {
		this.pagDesde = pagDesde;
	}

	public Integer getCantidadPag() {
		return cantidadPag;
	}

	public void setCantidadPag(Integer cantidadPag) {
		this.cantidadPag = cantidadPag;
	}

	@Override
	public String toString() {
		return "Paginacion [colOrderBy=" + colOrderBy + ", colOrderByDir=" + colOrderByDir + ", pagDesde=" + pagDesde
				+ ", cantidadPag=" + cantidadPag + "]";
	}

}
