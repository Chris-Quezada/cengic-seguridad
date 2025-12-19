package org.cengic.seguridad.web.security;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.beans.UsuarioSesion;
import org.cengic.seguridad.core.service.UsuarioSesionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import eu.bitwalker.useragentutils.UserAgent;

@Component
public class AuthenticationSuccessHandlerImpl extends SavedRequestAwareAuthenticationSuccessHandler {
	
	private static final Logger log = LoggerFactory.getLogger(AuthenticationSuccessHandlerImpl.class);

	@Value("${modulo.nombre}")
	private String modulo;
	
	@Autowired
	private UsuarioSesionService usuarioSesionService;
	
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, 
										HttpServletResponse response,
										Authentication authentication) throws IOException, ServletException {
		
		String name = authentication.getName();
		if (name.equalsIgnoreCase("unknown")) {
			String ruta = request.getContextPath() + "/salir";
			response.sendRedirect(ruta);
		} else {
			Usuario usuario = (Usuario) authentication.getPrincipal();
			
			String userAgentName = request.getHeader("user-agent");
			UserAgent userAgent = UserAgent.parseUserAgentString(userAgentName);
			
			String os = userAgent.getOperatingSystem().getName().toUpperCase();
			String browser = userAgent.getBrowser().toString().toUpperCase();
			String ip = request.getHeader("x-forwarded-for");
			
			if (ip == null) {
				ip = request.getRemoteAddr();
			}
			
			UsuarioSesion sesion = new UsuarioSesion();
			sesion.setIp(ip);
			sesion.setFecha(new Date());
			sesion.setNavegador(browser + " EN " + os);
			sesion.setUsuario(usuario);
			sesion.setModulo(modulo);
			
			try {
				usuarioSesionService.insertar(sesion);
			} catch (Exception e) {
				log.info("### Error insertando sesion de usuario <- {}", e);
			}
			
			super.onAuthenticationSuccess(request, response, authentication);
			
		}
	}

	
}
