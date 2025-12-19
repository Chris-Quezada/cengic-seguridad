package org.cengic.seguridad.auth.util;

import org.cengic.seguridad.core.beans.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {
	
	private static final Logger log = LoggerFactory.getLogger(SecurityUtil.class);

	private static String ANONYMOUS = "anonymous";
	private static Usuario usuario;

	/**
	 * Obtiene el usuario autenticado en el sistema
	 * @return Bean Usuario
	 */
	public static Usuario getUsuario() {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication != null) {
				Usuario principal = (Usuario) authentication.getPrincipal();
				if (principal != null) {
					usuario = principal;
				} else {
					usuario = new Usuario();
					usuario.setUsuario(ANONYMOUS);
				}
			}
		} catch (Exception e) {
			log.error("### error SecurityUtil>getUsuario <- {}", e.toString());
			usuario = new Usuario();
			usuario.setUsuario(ANONYMOUS);
		}
		return usuario;
	}
	
	public static String getUsuarioString() {
		String strUsuario = ANONYMOUS;
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication != null) {
			String principal = authentication.getName();
			if (principal != null) {
				strUsuario = principal;
			}
		}
		return strUsuario;
	}
	
	public static boolean isAnonymous() {
		return isAnonymous(getUsuario());
	}

	public static boolean isAnonymous(Usuario u) {
		return ANONYMOUS.equals(u.getUsuario());
	}
	
}
