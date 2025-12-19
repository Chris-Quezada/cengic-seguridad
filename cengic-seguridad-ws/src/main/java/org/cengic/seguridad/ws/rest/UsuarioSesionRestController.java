package org.cengic.seguridad.ws.rest;
 
import org.cengic.seguridad.core.beans.UsuarioSesion;
import org.cengic.seguridad.core.service.UsuarioSesionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioSesionRestController {
	
	private static final Logger log = LoggerFactory.getLogger(UsuarioSesionRestController.class);

	@Autowired
	private UsuarioSesionService usuarioSesionService;
	
	@PostMapping("/usuarios/sesiones/guardar")
	public String sesionGuardar(@RequestBody final UsuarioSesion usuarioSesion) {
		try {
			usuarioSesionService.insertar(usuarioSesion);
			return "SUCCESS";
		} catch (Exception e) {
			log.error("### Error en REST '/usuarios/sesiones/guardar' <- {}", e);
			return "ERROR";
		}
	}
}
