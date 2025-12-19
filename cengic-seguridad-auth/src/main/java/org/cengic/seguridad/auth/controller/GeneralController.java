package org.cengic.seguridad.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@ConfigurationProperties(value = "classpath:application.properties")
public class GeneralController {

	@Autowired
	private Environment env;
	
	@ModelAttribute("moduloNombre")
	public String modulo() {
		return env.getProperty("modulo.nombre");
	}
	
	@ModelAttribute("moduloAnio")
	public String anio() {
		return env.getProperty("modulo.anio");
	}
	
	@ModelAttribute("moduloVersion")
	public String version() {
		return env.getProperty("modulo.version");
	}
	
	@ModelAttribute("moduloLogoIcono")
	public String logoIcono() {
		return env.getProperty("modulo.logo.icono");
	}
	
	@ModelAttribute("moduloLogoColor")
	public String logoColor() {
		return env.getProperty("modulo.logo.color");
	}
	
}
