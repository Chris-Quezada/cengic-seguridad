package org.cengic.seguridad.auth.security;

import java.util.Collection;
import java.util.Collections;

import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service("customUserDetailsService")
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

	@Autowired
	private UsuarioService usuarioService;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuario = usuarioService.getUsuario(username);
		
		if (usuario == null || usuario.getId() == null) {
			throw new UsernameNotFoundException(username + " no ha sido encontrado.");
		}
		 // 🔎 LOG CLAVE: VER QUÉ LEE DE LA BD
        String pass = usuario.getContrasena();
        log.info("### Password desde BD para [{}] -> [{}] (len={})",
                username,
                pass,
                (pass != null ? pass.length() : null)
        );
        
		return new UsuarioDetails(usuario);
	}
	
	public static class UsuarioDetails implements UserDetails {
		
		private static final long serialVersionUID = 1L;
		
		private Usuario usuario;
		
		public UsuarioDetails(Usuario usuario) {
			this.usuario = usuario;
		}
		
		@Override
		public Collection<? extends GrantedAuthority> getAuthorities() {
			return Collections.emptyList();
		}

		@Override
		public String getPassword() {
			return usuario.getContrasena();
		}

		@Override
		public String getUsername() {
			return usuario.getUsuario();
		}

		@Override
		public boolean isAccountNonExpired() {
			return !usuario.isExpirado();
		}

		@Override
		public boolean isAccountNonLocked() {
			return !usuario.isBloqueado();
		}

		@Override
		public boolean isCredentialsNonExpired() {
			return !usuario.isContrasenaExpirada();
		}

		@Override
		public boolean isEnabled() {
			return usuario.isActivo();
		}

		public Usuario getUsuario() {
			return usuario;
		}

		public void setUsuario(Usuario usuario) {
			this.usuario = usuario;
		}
		
	}
	
}
