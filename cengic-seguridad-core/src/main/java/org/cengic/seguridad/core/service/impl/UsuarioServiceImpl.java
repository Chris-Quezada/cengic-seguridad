package org.cengic.seguridad.core.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Rol;
import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.repository.ModuloRepository;
import org.cengic.seguridad.core.repository.PermisoRepository;
import org.cengic.seguridad.core.repository.RolRepository;
import org.cengic.seguridad.core.repository.UsuarioRepository;
import org.cengic.seguridad.core.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private ModuloRepository moduloRepository;
	
	@Autowired
	private RolRepository rolRepository;
	
	@Autowired
	private PermisoRepository permisoRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public void insertar(Usuario usuario) throws Exception {
		
		if (usuario.getContrasena() != null && !usuario.getContrasena().trim().isEmpty()) {

			//PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
			//String hash = encoder.encode(usuario.getContrasena());
			// Hash correcto SIN prefijo {bcrypt}
			String hash = passwordEncoder.encode(usuario.getContrasena());
			usuario.setContrasena(hash);
		}
		
		usuarioRepository.insertar(usuario);
	}
	
	/**
	 * Actualiza un usuario.
	 * Si incluye una nueva contraseña, también se hashea.
	 */
	@Override
	public void actualizar(Usuario usuario) throws Exception {
		
		if (usuario.getContrasena() != null && !usuario.getContrasena().trim().isEmpty()) {

			//PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
			//String hash = encoder.encode(usuario.getContrasena());
			// Hash uniforme basado en BCrypt
			String hash = passwordEncoder.encode(usuario.getContrasena());
			usuario.setContrasena(hash);
		}
		
		usuarioRepository.actualizar(usuario);
	}
	
	@Override
	public void eliminar(Usuario usuario) throws Exception {
		usuarioRepository.eliminar(usuario);
	}
	
	@Override
	public void actualizarContrasena(Usuario usuario) throws Exception {
		
		  // Usar SIEMPRE tu BCryptPasswordEncoder del bean
	    String hash = passwordEncoder.encode(usuario.getContrasena());
	    usuario.setContrasena(hash);
	    usuarioRepository.actualizarContrasena(usuario);
	    
//		PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
//		String hash = encoder.encode(usuario.getContrasena());
//		usuario.setContrasena(hash);
//		usuarioRepository.actualizarContrasena(usuario);
//		usuarioRepository.actualizarContrasena(usuario);
	}
	
	@Override
	public void actualizarActivo(Usuario usuario) throws Exception {
		usuarioRepository.actualizarActivo(usuario);
	}

	@Override
	public Usuario getUsuario(String usuario) {
		return usuarioRepository.getUsuarioByUsuario(usuario);
	}
	
	@Override
	public Usuario getUsuarioByUsuarioAndModulo(String usuario, String modulo) {
		List<Modulo> modulos = moduloRepository.getModulosByUsuario(usuario);
		List<Permiso> permisos = permisoRepository.getPermisosByModuloUsuario(modulo, usuario);
		Rol rol = rolRepository.getRolByModuloUsuario(modulo, usuario);
		
		Usuario retUsuario = usuarioRepository.getUsuarioByUsuarioAndModulo(usuario, modulo);
		if (retUsuario != null) {
			retUsuario.setModulos(modulos);
			retUsuario.setPermisos(permisos);
			retUsuario.setPermisosString(permisosToListString(permisos));
			retUsuario.setRol(rol);
		}
		return retUsuario;
	}

	@Override
	public Resultado<Usuario> getUsuarios(Usuario usuario, Paginacion paginacion) {
		List<Usuario> usuarios = usuarioRepository.getUsuarios(usuario, paginacion);
		return new Resultado<>(usuario.getRows(), usuarios);
	}

	private List<String> permisosToListString(List<Permiso> permisos) {
		List<String> permisosString = new ArrayList<>();
		for (Permiso p : permisos) {
			permisosString.add(p.getCodigo());
		}
		return permisosString;
	}
	
}
