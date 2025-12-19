package org.cengic.seguridad.web.controller;

import org.cengic.seguridad.web.util.SecurityUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {
	
	private static final Logger log = LoggerFactory.getLogger(InicioController.class);

	@GetMapping("/")
	public String index() {
		//return SecurityUtil.isAnonymous() ? "redirect:/login" : "redirect:/inicio";
		return "redirect:/inicio";
	}
	
	@GetMapping("/inicio")
	public String inicioPage(Model model) {
		log.info("### inicio page ###");
		log.info("### securityutil usuario <- {}", SecurityUtil.getUsuario());
		model.addAttribute("usuario", SecurityUtil.getUsuario());
		return "inicio";
	}
	
}
