package org.cengic.seguridad.web.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.cengic.seguridad.core.beans.Congregacion;
import org.cengic.seguridad.core.beans.Grupo;
import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Pais;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.Rol;
import org.cengic.seguridad.core.beans.Usuario;
import org.cengic.seguridad.core.beans.UsuarioModulo;
import org.cengic.seguridad.core.beans.UsuarioPermiso;
import org.cengic.seguridad.core.beans.Zona;
import org.cengic.seguridad.core.service.ModuloService;
import org.cengic.seguridad.core.service.PermisoService;
import org.cengic.seguridad.core.service.UsuarioService;
import org.cengic.seguridad.web.controller.helper.ResponseMessage;
import org.cengic.seguridad.web.util.SecurityUtil;
import org.cengic.seguridad.web.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UsuarioPerfilController {

	private static final Logger log = LoggerFactory.getLogger(UsuarioPerfilController.class);

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ModuloService moduloService;

	@Autowired
	private PermisoService permisoService;



	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@GetMapping("/usuarios/{usuario}")
	public String usuarioPerfilPage(@PathVariable("usuario") String usuario, Model model) {
		log.info("### usuario perfil page ###");
		Usuario usuarioForm = usuarioService.getUsuario(usuario);
//		List<Grupo> grupoZonas = grupoService.getGrupoZonasByPais(usuarioForm.getPais().getCodigo());
//		List<Zona> zonas = zonaService.getZonasByPais(usuarioForm.getPais().getCodigo());
		
//		List<Congregacion> iglesiasList  = congregacionService.getCongregacionIglesia(usuarioForm.getZonaAlcance().getId());

//		model.addAttribute("iglesiasList", iglesiasList);
//		model.addAttribute("grupoZonasList", grupoZonas);
//		model.addAttribute("zonasList", zonas);
		model.addAttribute("usuarioForm", usuarioForm);

		return "usuarioPerfil";
	}

//	YA ESTA ================
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/datos/actualizar")
	public @ResponseBody ResponseMessage guardar(@ModelAttribute("usuarioForm") Usuario usuarioForm,
			BindingResult usuarioBinding) {
		log.info("### usuario actualizar <- {}", usuarioForm);
		try {
			usuarioForm.setUsuarioCreacion(SecurityUtil.getUsuario());

			if (usuarioBinding.hasErrors()) {
				return new ResponseMessage("ERROR", usuarioBinding.toString());
			}

			usuarioService.actualizar(usuarioForm);
			return new ResponseMessage("SUCCESS", "Usuario actualizado");
		} catch (Exception e) {
			log.error("### error usuario guardar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
//	YA ESTA ===============
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/modulos/list/ajax")
	public @ResponseBody ResponseMessage usuarioPerfilModulos(@RequestParam Map<String, String> requestParams) {
		log.info("### usuario perfil modulos con params <- {}", requestParams);
		try {
			Integer usuarioId = Integer.valueOf(requestParams.get("usuarioId"));
			List<UsuarioModulo> modulos = moduloService.getModulosByUsuarioId(usuarioId);
			return new ResponseMessage("SUCCESS", modulos);
		} catch (Exception e) {
			log.error("### error en usuario perfil modulos <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
// YA ESTA ====================================
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{usuarioId}/modulos/{moduloId}/eliminar")
	public @ResponseBody ResponseMessage usuarioPerfilModuloEliminar(@PathVariable("usuarioId") Integer usuarioId,
			@PathVariable("moduloId") Integer moduloId) {
		log.info("### usuario perfil modulo eliminar con usuarioId <- {} y moduloId <- {}", usuarioId, moduloId);
		try {
			UsuarioModulo usuarioModulo = new UsuarioModulo();
			usuarioModulo.setUsuario(new Usuario(usuarioId));
			usuarioModulo.setModulo(new Modulo(moduloId));
			moduloService.eliminarUsuarioModulo(usuarioModulo);
			return new ResponseMessage("SUCCESS", "M\u00F3dulo eliminado");
		} catch (Exception e) {
			log.error("### usuario perfil modulo eliminar error <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}

//	YA ESTA =======
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{usuarioId}/modulos/{moduloId}/agregar")
	public @ResponseBody ResponseMessage usuarioPerfilModuloAgregar(@PathVariable("usuarioId") Integer usuarioId,
			@PathVariable("moduloId") Integer moduloId) {
		log.info("### usuario perfil modulo agregar con usuarioId <- {} y moduloId <- {}", usuarioId, moduloId);
		try {
			UsuarioModulo usuarioModulo = new UsuarioModulo();
			usuarioModulo.setUsuario(new Usuario(usuarioId));
			usuarioModulo.setModulo(new Modulo(moduloId));
			usuarioModulo.setUsuarioCreacion(SecurityUtil.getUsuario());
			moduloService.insertarUsuarioModulo(usuarioModulo);
			return new ResponseMessage("SUCCESS", "M\u00F3dulo agregado");
		} catch (Exception e) {
			log.error("### usuario perfil modulo agregar error <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage(), "No se puede agregar");
		}
	}
//YA ESTA =========
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{usuarioId}/modulos/{moduloId}/rol/{rolId}/actualizar")
	public @ResponseBody ResponseMessage usuarioPerfilModuloActualizar(@PathVariable("usuarioId") Integer usuarioId,
			@PathVariable("moduloId") Integer moduloId, @PathVariable("rolId") Integer rolId) {
		log.info("### usuario perfil modulo actualizar con usuarioId <- {} y moduloId <- {}", usuarioId, moduloId);
		try {
			UsuarioModulo usuarioModulo = new UsuarioModulo();
			usuarioModulo.setUsuario(new Usuario(usuarioId));
			usuarioModulo.setModulo(new Modulo(moduloId));
			usuarioModulo.setRol(new Rol(rolId));
			usuarioModulo.setUsuarioModificacion(SecurityUtil.getUsuario());
			moduloService.actualizarUsuarioModulo(usuarioModulo);
			return new ResponseMessage("SUCCESS", "Rol actualizado");
		} catch (Exception e) {
			log.error("### usuario perfil modulo actualizar error <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
//YA ESTA =========
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/permisos/list/ajax")
	public @ResponseBody ResponseMessage usuarioPerfilPermisos(@RequestParam Map<String, String> requestParams) {
		log.info("### usuario perfil permisos con params <- {}", requestParams);
		try {
			String moduloId = requestParams.get("moduloId");
			Integer usuarioId = Integer.valueOf(requestParams.get("usuarioId"));

			List<Permiso> permisos = new ArrayList<>();
			if (!StringUtil.isEmpty(moduloId)) {
				permisos = permisoService.getPermisosByModuloIdUsuarioId(Integer.parseInt(moduloId), usuarioId);
			}
			return new ResponseMessage("SUCCESS", permisos);
		} catch (Exception e) {
			log.error("### error en usuario perfil permisos <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}

//	YA ESTA  ===
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{usuarioId}/modulos/{moduloId}/permisos/{permisoId}/agregar")
	public @ResponseBody ResponseMessage usuarioPerfilPermisoAgregar(@PathVariable("usuarioId") Integer usuarioId,
			@PathVariable("moduloId") Integer moduloId, @PathVariable("permisoId") Integer permisoId) {
		log.info("### usuario perfil modulo agregar con usuarioId <- {}, moduloId <- {} y permisoId <- {}", usuarioId,
				moduloId, permisoId);
		try {
			UsuarioPermiso usuarioPermiso = new UsuarioPermiso();
			usuarioPermiso.setModulo(new Modulo(moduloId));
			usuarioPermiso.setUsuario(new Usuario(usuarioId));
			usuarioPermiso.setPermiso(new Permiso(permisoId));
			usuarioPermiso.setUsuarioCreacion(SecurityUtil.getUsuario());
			permisoService.insertarUsuarioPermiso(usuarioPermiso);
			return new ResponseMessage("SUCCESS", "Permiso agregado");
		} catch (Exception e) {
			log.error("### usuario perfil permiso agregar error <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage(), "No se puede agregar");
		}
	}

//	YA ESTA ===============
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/usuarios/{usuarioId}/modulos/{moduloId}/permisos/{permisoId}/eliminar")
	public @ResponseBody ResponseMessage usuarioPerfilPermisoEliminar(@PathVariable("usuarioId") Integer usuarioId,
			@PathVariable("moduloId") Integer moduloId, @PathVariable("permisoId") Integer permisoId) {
		log.info("### usuario perfil permiso eliminar con usuarioId <- {}, moduloId <- {} y permisoId <- {}", usuarioId,
				moduloId, permisoId);
		try {
			UsuarioPermiso usuarioPermiso = new UsuarioPermiso();
			usuarioPermiso.setModulo(new Modulo(moduloId));
			usuarioPermiso.setUsuario(new Usuario(usuarioId));
			usuarioPermiso.setPermiso(new Permiso(permisoId));
			permisoService.eliminarUsuarioPermiso(usuarioPermiso);
			return new ResponseMessage("SUCCESS", "Permiso eliminado");
		} catch (Exception e) {
			log.error("### usuario perfil permiso eliminar error <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
}
