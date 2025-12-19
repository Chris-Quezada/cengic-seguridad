package org.cengic.seguridad.web.security;

import java.util.Map;

import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.resource.PrincipalExtractor;
import org.springframework.stereotype.Component;

@Component
public class PrincipalExtractorImpl implements PrincipalExtractor {
	
	private static final Logger log = LoggerFactory.getLogger(PrincipalExtractorImpl.class);

	@Value("${modulo.nombre}")
	private String modulo;
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Override
	public Object extractPrincipal(Map<String, Object> map) {
		log.info("### map <- {}", map);
		String username = (String) map.get("name");
		
		Usuario usuario = usuarioService.getUsuarioByUsuarioAndModulo(username, modulo);
		if (usuario != null) {
			//usuario.setFoto(map.get("picture").toString());
		}
		return usuario;
	}

}
