package org.cengic.seguridad.web.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.cengic.seguridad.core.beans.Plantilla;
import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.PlantillaService;
import org.cengic.seguridad.core.service.UsuarioService;
import org.cengic.seguridad.web.controller.helper.ResponseMessage;
import org.cengic.seguridad.web.util.SecurityUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class LoginController {
	
	private static final Logger log = LoggerFactory.getLogger(LoginController.class);
	
//	@Autowired
//	private ApplicationProperties applicationProperties;
	
	@Autowired
	private Environment env;
	
	@Autowired
	private PlantillaService plantillaService;
	
	@Autowired
	private UsuarioService usuarioService;
	
//	@Autowired
//	private MailSender mailSender;
	
	@GetMapping("/login")
	public String loginPage() {
		log.info("### login page ###");
		return SecurityUtil.isAnonymous() ? "login" : "redirect:/";
	}
	
	@GetMapping("/recuperar")
	public String recuperarPage() {
		log.info("### recuperar page ###");
		return SecurityUtil.isAnonymous() ? "recuperar" : "redirect:/";
	}
	
	@PostMapping("/recuperar-contrasena")
	public
	@ResponseBody
	ResponseMessage recuperarContrasena(@Param("email") String email) {
		log.info("### recuperar contrasena email <- {}", email);
		try {
			Usuario usuario = usuarioService.getUsuario(email);
			
			if (usuario == null) {
				return new ResponseMessage("ERROR", "E-mail no encontrado.");
			}
			
			Plantilla plantilla = plantillaService.getPlantillaByCodigo("RECUPERAR_CONTRASENA");
			
			Map<String, String> params = new HashMap<>();
			params.put("${NOMBRE_MODULO}", env.getProperty("modulo.name"));
			params.put("${FECHA_ACTUAL}", new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
			params.put("${USUARIO_NOMBRES}", usuario.getNombres());
			params.put("${USUARIO_APELLIDOS}", usuario.getApellidos());
			params.put("${USUARIO_USUARIO}", usuario.getUsuario());
			params.put("${USUARIO_EMAIL}", usuario.getEmail());
			params.put("${USUARIO_CONTRASENA}", usuario.getContrasena());
			params.put("${URL_MODULO}", env.getProperty("modulo.url"));
			
//			mailSender.send(plantilla.getNombre(), plantilla.getContenido(), params, usuario.getEmail());
			
			return new ResponseMessage("SUCCESS", "Se ha enviado las instrucciones al e-mail.");
		} catch (Exception e) {
			log.error("error en recuperar-contrasena <- {}", e);
			return new ResponseMessage("ERROR", e.toString());
		}
	}
	
	
}
