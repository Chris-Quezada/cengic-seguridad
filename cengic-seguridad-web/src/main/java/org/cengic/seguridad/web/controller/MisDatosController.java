package org.cengic.seguridad.web.controller;

import java.security.Principal;

import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.cengic.seguridad.web.controller.helper.ResponseMessage;
import org.cengic.seguridad.web.util.SecurityUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MisDatosController {
	
	private static final Logger log = LoggerFactory.getLogger(MisDatosController.class);

	@Autowired
	private UsuarioService usuarioService;
	
	@GetMapping("/mis-datos")
	public String misDatosPage(Model model, Principal principal) {
		log.info("### mis datos ###");
		model.addAttribute("usuario", usuarioService.getUsuario(principal.getName()));
		return "misDatos";
	}
	
	@GetMapping("/mis-datos/actualizar/contrasena/{contrasena}")
	public 
	@ResponseBody 
	ResponseMessage getContrasenaActual(@PathVariable("contrasena") String contrasena) {
		log.info("### obtener contrasena de usuario actual ###");
		try {
			Usuario usuarioActual = usuarioService.getUsuario(SecurityUtil.getUsuarioString());
			if (usuarioActual.getContrasena().trim().equals(contrasena.trim())) {
				return new ResponseMessage("SUCCESS", true);
			} else {
				return new ResponseMessage("SUCCESS", false);
			}
		} catch (Exception e) {
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
	@PostMapping("/mis-datos/actualizar/contrasena")
	public @ResponseBody ResponseMessage actualizarContrasena(@RequestParam("contrasenaNueva") String contrasenaNueva,
																@RequestParam("contrasenaActual") String contrasenaActual,
																@RequestParam("confirmarContrasenaNueva") String confirmarContrasenaNueva) {
		log.info("### actualizar contrasensena actual <- {}, a nueva <- {}", contrasenaActual, contrasenaNueva);
		try {
			if (contrasenaNueva.trim().equals(confirmarContrasenaNueva.trim())) {
				Usuario usuario = SecurityUtil.getUsuario();
				usuario.setContrasena(contrasenaNueva);
				usuario.setUsuarioModificacion(usuario);
				usuarioService.actualizarContrasena(usuario);
				return new ResponseMessage("SUCCESS", "Contrase\u00F1a actualizada");
			} else {
				return new ResponseMessage("SUCCESS", "Las Contrase\u00F1as no coinciden");
			}
		} catch (Exception e) {
			log.error("### error en actualizar contrasena <- {}", e);
			return new ResponseMessage("ERROR", e.toString());
		}
	}
	
}
