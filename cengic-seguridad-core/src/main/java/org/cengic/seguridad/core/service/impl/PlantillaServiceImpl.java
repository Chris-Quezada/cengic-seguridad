package org.cengic.seguridad.core.service.impl;

import org.cengic.seguridad.core.beans.Plantilla;
import org.cengic.seguridad.core.repository.PlantillaRepository;
import org.cengic.seguridad.core.service.PlantillaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlantillaServiceImpl implements PlantillaService {

	@Autowired
	private PlantillaRepository plantillaRepository;
	
	@Override
	public Plantilla getPlantillaByCodigo(String codigo) {
		return plantillaRepository.getPlantillaByCodigo(codigo);
	}

}
