package org.cengic.seguridad.web.controller;

import java.util.List;

import org.cengic.seguridad.core.beans.Grupo;
import org.cengic.seguridad.core.beans.Pais;
import org.cengic.seguridad.core.beans.Resumen;
import org.cengic.seguridad.core.service.ResumenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ConfigurationProperties(value = "classpath:application.properties")
@ControllerAdvice
public class GeneralController {

//	
//	@Autowired
//	private ApplicationProperties applicationProperties;

	@Autowired
	private Environment env;

//	@Autowired
//	private PaisService paisService;
//
//	@Autowired
//	private GrupoService grupoService;

	@Autowired
	private ResumenService resumenService;

	@ModelAttribute("resumen")
	public Resumen resumen() {
		return resumenService.getResumen();
	}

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

//	@ModelAttribute("paisesList")
//	public List<Pais> paisesList() {
//		List<Pais> paisesList = paisService.getPaises();
//		return paisesList;
//	}

//	@ModelAttribute("grupoPaisesList")
//	public List<Grupo> grupoPaisesList() {
//		List<Grupo> grupoPaisesList = grupoService.getGrupoPaises();
//		return grupoPaisesList;
//	}

}
