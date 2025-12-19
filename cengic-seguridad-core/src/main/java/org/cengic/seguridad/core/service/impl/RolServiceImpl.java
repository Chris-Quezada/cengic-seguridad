package org.cengic.seguridad.core.service.impl;

import java.util.List;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Rol;
import org.cengic.seguridad.core.repository.RolRepository;
import org.cengic.seguridad.core.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RolServiceImpl implements RolService {

	@Autowired
	private RolRepository rolRepository;
	
	@Override
	public void insertar(Rol rol) throws Exception {
		rolRepository.insertar(rol);
	}

	@Override
	public void actualizar(Rol rol) throws Exception {
		rolRepository.actualizar(rol);
	}

	@Override
	public void eliminar(Rol rol) throws Exception {
		rolRepository.eliminar(rol);
	}

	@Override
	public Rol getRolById(Integer id) {
		return rolRepository.getRolById(id);
	}

	@Override
	public Resultado<Rol> getRoles(Rol rol, Paginacion paginacion) {
		List<Rol> roles = rolRepository.getRoles(rol, paginacion);
		return new Resultado<>(rol.getRows(), roles);
	}

}
