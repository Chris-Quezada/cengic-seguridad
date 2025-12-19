package org.cengic.seguridad.core.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Resultado<T> implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Integer rows = 0;
	private List<T> data = new ArrayList<>();
	
	public Resultado() {
	}
	
	public Resultado(Integer rows, List<T> data) {
		this.rows = rows;
		this.data = data;
	}
	
	public Integer getRows() {
		return rows;
	}

	public void setRows(Integer rows) {
		this.rows = rows;
	}

	public List<T> getData() {
		return data;
	}

	public void setData(List<T> data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Resultado [rows=" + rows + ", data=" + data + "]";
	}
	
}
