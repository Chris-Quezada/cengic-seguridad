package org.cengic.seguridad.core.service.impl;

import org.cengic.seguridad.core.beans.UsuarioSesion;
import org.cengic.seguridad.core.repository.UsuarioSesionRepository;
import org.cengic.seguridad.core.service.UsuarioSesionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioSesionServiceImpl implements UsuarioSesionService {

	@Autowired
	private UsuarioSesionRepository usuarioSesionRepository;
	
	@Override
	@Transactional
	public void insertar(UsuarioSesion usuarioSesion) throws Exception {
		usuarioSesionRepository.insertar(usuarioSesion);
	}

}
