package org.cengic.seguridad.auth.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.cengic.seguridad.auth.util.SecurityUtil;
import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.service.ModuloService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LogoutController {
	
	private static final Logger log = LoggerFactory.getLogger(LogoutController.class);

	@Autowired
	private ModuloService moduloService;
	
	@RequestMapping("/exit")
	public void exit(HttpServletRequest request, HttpServletResponse response) {
		try {
			List<Modulo> modulos = moduloService.getModulosByUsuario(SecurityUtil.getUsuarioString());
			for (Modulo modulo : modulos) {
				String nombreModulo = "/" + modulo.getNombre().toLowerCase();
				log.info("####### MODULO <- {}", nombreModulo);
				this.removeCookie("JSESSIONID", nombreModulo, response); // NO SE ESPECIFICA EL DOMINIO O DNS PARA QUE FUNCIONE
			}
	        new SecurityContextLogoutHandler().logout(request, null, null);
			response.sendRedirect(request.getHeader("referer"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void removeCookie(String cookieName, String path, HttpServletResponse response) {
		Cookie cookie = new Cookie(cookieName, "");
		cookie.setPath(path);
		cookie.setMaxAge(0);
		response.addCookie(cookie);
	}
	
}
