package org.cengic.seguridad.core.repository;

import org.apache.ibatis.annotations.Mapper;
import org.cengic.seguridad.core.beans.Plantilla;

@Mapper
public interface PlantillaRepository {

	public Plantilla getPlantillaByCodigo(String codigo);
	
}
