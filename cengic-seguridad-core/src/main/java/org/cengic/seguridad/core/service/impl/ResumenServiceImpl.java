package org.cengic.seguridad.core.service.impl;

import org.cengic.seguridad.core.beans.Resumen;
import org.cengic.seguridad.core.repository.ResumenRepository;
import org.cengic.seguridad.core.service.ResumenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResumenServiceImpl implements ResumenService {
	
	@Autowired
	private ResumenRepository resumenRepository;

	@Override
	public Resumen getResumen() {
		return resumenRepository.getResumen();
	}

}
