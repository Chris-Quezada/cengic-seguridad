package org.cengic.seguridad.ws.rest;
 
import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioRestController {

	@Autowired
	private UsuarioService usuarioService;
	//TREA EL USUARIO POR EL EMAIL
	@GetMapping("/usuarios/{email:.+}")
	public Usuario getUsuario(@PathVariable("email") String email) {
		return usuarioService.getUsuario(email);
	}
	
//	TE TRAE UN USUARIO POR EMAIL Y EL MODULO
	@GetMapping("/usuarios/{email:.+}/{modulo}")
	public Usuario getUsuarioByUsuarioAndModulo(@PathVariable("email") String email,
												@PathVariable("modulo") String modulo) {
		return usuarioService.getUsuarioByUsuarioAndModulo(email, modulo);
	}

}
