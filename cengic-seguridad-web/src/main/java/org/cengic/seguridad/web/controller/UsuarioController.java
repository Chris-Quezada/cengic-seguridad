package org.cengic.seguridad.web.controller;

import java.security.Principal;
import java.util.Map;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.service.UsuarioService;
import org.cengic.seguridad.web.controller.helper.ResponseMessage;
import org.cengic.seguridad.web.util.DataTableUtil;
import org.cengic.seguridad.web.util.SecurityUtil;
import org.cengic.seguridad.web.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UsuarioController {

	private static final Logger log = LoggerFactory.getLogger(UsuarioController.class);

	@Autowired
	private UsuarioService usuarioService;

	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@GetMapping("/usuarios")
	public String usuarioPage(@ModelAttribute("usuarioForm") Usuario usuarioForm,
			@ModelAttribute("usuarioResetearContrasenaForm") Usuario usuarioResetearContrasenaForm) {
		log.info("### usuario page ###");
		return "usuario";
	}

	@GetMapping("/user")
	@ResponseBody
	public Principal user(@AuthenticationPrincipal Principal user) {
		return user;
	}

//	YA ESTA ============
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/list/ajax")
	public @ResponseBody ResponseEntity<Map<String, Object>> rolListAjax(
			@RequestParam Map<String, String> requestParams) {
		log.info("### usuarios list ajax con params <- {}", requestParams);
		try {
			Usuario usuario = new Usuario();

			String filNombres = requestParams.get("filNombre");
			if (!StringUtil.isEmpty(filNombres)) {
				usuario.setNombres(filNombres);
			}

			String filApellidos = requestParams.get("filApellidos");
			if (!StringUtil.isEmpty(filApellidos)) {
				usuario.setApellidos(filApellidos);
			}

			String filUsuario = requestParams.get("filUsuario");
			if (!StringUtil.isEmpty(filUsuario)) {
				usuario.setUsuario(filUsuario);
			}

			String filEmail = requestParams.get("filEmail");
			if (!StringUtil.isEmpty(filEmail)) {
				usuario.setEmail(filEmail);
			}

			Paginacion paginacion = DataTableUtil.getPaginacion(requestParams);
			Resultado<Usuario> resultado = usuarioService.getUsuarios(usuario, paginacion);
			Map<String, Object> responseMap = DataTableUtil.getResponseMap(requestParams, resultado);

			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (Exception e) {
			log.error("### error usuarios list ajax <- {}", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
//YA ESTA =================
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/actualizar/{id}/activo/{activo}")
	public @ResponseBody ResponseMessage usuarioActualizarActivo(@PathVariable("id") Integer usuarioId,
			@PathVariable("activo") boolean activo) {
		log.info("### id <- {} y activo <- {}", usuarioId, activo);
		try {
			Usuario usuario = new Usuario();
			usuario.setId(usuarioId);
			usuario.setActivo(activo);
			usuario.setUsuarioModificacion(SecurityUtil.getUsuario());
			usuarioService.actualizarActivo(usuario);

			String mensaje = activo ? "Activo" : "Inactivo";
			return new ResponseMessage("SUCCESS", mensaje);
		} catch (Exception e) {
			log.error("### error usuario actualizar activo <- {}", e.toString());
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
//===== YA ESTA
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/guardar")
	public @ResponseBody ResponseMessage guardar(@ModelAttribute("usuarioForm") Usuario usuarioForm,
			BindingResult usuarioBinding) {
		log.info("### usuario guardar <- {}", usuarioForm);
		try {
			usuarioForm.setUsuarioCreacion(SecurityUtil.getUsuario());

			if (usuarioBinding.hasErrors()) {
				return new ResponseMessage("ERROR", usuarioBinding.toString());
			}

			usuarioService.insertar(usuarioForm);
			return new ResponseMessage("SUCCESS", "Usuario registrado");
		} catch (Exception e) {
			log.error("### error usuario guardar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	//===== YA ESTA
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{id}/eliminar")
	public @ResponseBody ResponseMessage eliminar(@ModelAttribute("id") Integer usuarioId) {
		log.info("### usuario eliminar por id <- {}", usuarioId);
		try {
			Usuario usuario = new Usuario();
			usuario.setId(usuarioId);
			usuario.setUsuarioEliminacion(SecurityUtil.getUsuario());
			usuarioService.eliminar(new Usuario(usuarioId));
			return new ResponseMessage("SUCCESS", "Usuario eliminado");
		} catch (Exception e) {
			log.error("### error usuario eliminar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	//===== YA ESTA
	@PostMapping("/usuarios/resetear-contrasena")
	public @ResponseBody ResponseMessage resetearContrasena(
			@ModelAttribute("usuarioResetearContrasenaForm") Usuario usuarioResetearContrasenaForm,
			BindingResult usuarioResetearContrasenaBinding) {
		log.info("### usuario resetear contrasena <- {}", usuarioResetearContrasenaForm);
		try {
			usuarioResetearContrasenaForm.setUsuarioModificacion(SecurityUtil.getUsuario());

			if (usuarioResetearContrasenaBinding.hasErrors()) {
				return new ResponseMessage("ERROR", usuarioResetearContrasenaBinding.toString());
			}

			usuarioService.actualizarContrasena(usuarioResetearContrasenaForm);
			return new ResponseMessage("SUCCESS", "Contrase\u00F1a reseteada");
		} catch (Exception e) {
			log.error("### error usuario resetear contrasena <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}

}
