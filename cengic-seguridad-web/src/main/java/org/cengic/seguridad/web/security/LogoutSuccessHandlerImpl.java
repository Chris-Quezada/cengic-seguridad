package org.cengic.seguridad.web.security;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class LogoutSuccessHandlerImpl extends SimpleUrlLogoutSuccessHandler {
	
	private static final Logger log = LoggerFactory.getLogger(LogoutSuccessHandlerImpl.class);

	@Override
	public void onLogoutSuccess(HttpServletRequest request, 
								HttpServletResponse response, 
								Authentication authentication) throws IOException, ServletException {
		log.info("### logout with principal <- {}", authentication);
		
		if (authentication != null) {
			String name = authentication.getName();
			if (name.equalsIgnoreCase("unknown")) {
				String ruta = request.getContextPath() + "/?denegado";
				response.sendRedirect(ruta);
			} else {
				super.onLogoutSuccess(request, response, authentication);
			}
		} else {
			super.onLogoutSuccess(request, response, authentication);
		}
		
	}

}
