package org.cengic.seguridad.auth.controller;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class InicioController {
	
	private static final Logger log = LoggerFactory.getLogger(InicioController.class);

	@Value("${seguridad-url}")
	private String urlSeguridad;
	
	@GetMapping("/")
	public ModelAndView indexPage(HttpServletResponse httpServletResponse) {
		log.info("### REDIRECT TO <- {}", urlSeguridad);
		return new ModelAndView("redirect:" + urlSeguridad);
	}
	
}
