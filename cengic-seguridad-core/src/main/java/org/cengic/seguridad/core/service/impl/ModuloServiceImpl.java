package org.cengic.seguridad.core.service.impl;

import java.util.List;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.UsuarioModulo;
import org.cengic.seguridad.core.repository.ModuloRepository;
import org.cengic.seguridad.core.service.ModuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ModuloServiceImpl implements ModuloService {

	@Autowired
	private ModuloRepository moduloRepository;
	
	@Override
	public void insertar(Modulo modulo) throws Exception {
		moduloRepository.insertar(modulo);
	}

	@Override
	public void actualizar(Modulo modulo) throws Exception {
		moduloRepository.actualizar(modulo);
	}

	@Override
	public void eliminar(Modulo modulo) throws Exception {
		moduloRepository.eliminar(modulo);
	}
	
	@Override
	public Modulo getModuloById(Integer id) {
		return moduloRepository.getModuloById(id);
	}
	
	@Override
	public Resultado<Modulo> getModulos(Modulo modulo, Paginacion paginacion) {
		List<Modulo> modulos = moduloRepository.getModulos(modulo, paginacion);
		return new Resultado<>(modulo.getRows(), modulos);
	}
	
	@Override
	public void insertarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception {
		moduloRepository.insertarUsuarioModulo(usuarioModulo);
	}
	
	@Override
	public void actualizarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception {
		moduloRepository.actualizarUsuarioModulo(usuarioModulo);
	}
	
	@Override
	public void eliminarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception {
		moduloRepository.eliminarUsuarioModulo(usuarioModulo);
	}

	@Override
	public List<UsuarioModulo> getModulosByUsuarioId(Integer usuarioId) {
		return moduloRepository.getModulosByUsuarioId(usuarioId);
	}

	@Override
	public List<Modulo> getModulosByUsuario(String usuario) {
		return moduloRepository.getModulosByUsuario(usuario);
	}

}
