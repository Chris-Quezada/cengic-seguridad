package org.cengic.seguridad.web.security;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.resource.AuthoritiesExtractor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Component;

@Component
public class AuthoritiesExtractorImpl implements AuthoritiesExtractor {
	
	private static final Logger log = LoggerFactory.getLogger(AuthoritiesExtractorImpl.class);

	@Value("${modulo.nombre}")
	private String modulo;
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Override
	public List<GrantedAuthority> extractAuthorities(Map<String, Object> map) {
		log.info("### map <- {}", map);
		String username = (String) map.get("name");
		
		Usuario usuario = usuarioService.getUsuarioByUsuarioAndModulo(username, modulo);
		log.info("### usuario <- {}", usuario);
		
		if (usuario == null || usuario.getRol() == null) {
			return Collections.<GrantedAuthority> emptyList();
		}
		
		return AuthorityUtils.createAuthorityList(usuario.getRol().getNombre());
	}

}
