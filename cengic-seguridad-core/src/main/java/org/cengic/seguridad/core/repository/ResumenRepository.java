package org.cengic.seguridad.core.repository;

import org.apache.ibatis.annotations.Mapper;
import org.cengic.seguridad.core.beans.Resumen;

@Mapper
public interface ResumenRepository {

	public Resumen getResumen();
	
}
