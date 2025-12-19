package org.cengic.seguridad.core.service.impl;

import java.util.List;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.UsuarioPermiso;
import org.cengic.seguridad.core.repository.PermisoRepository;
import org.cengic.seguridad.core.service.PermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PermisoServiceImpl implements PermisoService {

	@Autowired
	private PermisoRepository permisoRepository;
	
	@Override
	public void insertar(Permiso permiso) throws Exception {
		permisoRepository.insertar(permiso);
	}

	@Override
	public void actualizar(Permiso permiso) throws Exception {
		permisoRepository.actualizar(permiso);
	}

	@Override
	public void eliminar(Permiso permiso) throws Exception {
		permisoRepository.eliminar(permiso);
	}

	@Override
	public Permiso getPermisoById(Integer id) {
		return permisoRepository.getPermisoById(id);
	}
	
	@Override
	public Permiso getPermisoByCodigo(String codigo) {
		return permisoRepository.getPermisoByCodigo(codigo);
	}

	@Override
	public Resultado<Permiso> getPermisos(Permiso permiso, Paginacion paginacion) {
		List<Permiso> permisos = permisoRepository.getPermisos(permiso, paginacion);
		return new Resultado<>(permiso.getRows(), permisos);
	}

	@Override
	public List<Permiso> getPermisosByModuloIdUsuarioId(Integer moduloId, Integer usuarioId) {
		return permisoRepository.getPermisosByModuloIdUsuarioId(moduloId, usuarioId);
	}

	@Override
	public void insertarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception {
		permisoRepository.insertarUsuarioPermiso(usuarioPermiso);
	}

	@Override
	public void eliminarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception {
		permisoRepository.eliminarUsuarioPermiso(usuarioPermiso);
	}

	@Override
	public List<Permiso> getPermisosByModuloUsuario(String modulo, String usuario) {
		return permisoRepository.getPermisosByModuloUsuario(modulo, usuario);
	}

}
