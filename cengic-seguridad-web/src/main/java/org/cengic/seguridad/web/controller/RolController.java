package org.cengic.seguridad.web.controller;

import java.util.Map;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Rol;
import org.cengic.seguridad.core.service.RolService;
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
public class RolController {
	
	private static final Logger log = LoggerFactory.getLogger(RolController.class);

	@Autowired
	private RolService rolService;
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@GetMapping("/roles")
	public
	String rolPage(@ModelAttribute("rolForm") Rol rolForm) {
		log.info("### roles page ###");
		return "rol";
	}
	
//	YA ESTA  =========
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/roles/list/ajax")
	public
	@ResponseBody
	ResponseEntity<Map<String, Object>> rolListAjax(@RequestParam Map<String, String> requestParams) {
		log.info("### roles list ajax con params <- {}",requestParams);
		try {
			Rol rol = new Rol();
			
			String filNombre = requestParams.get("filNombre");
			if (!StringUtil.isEmpty(filNombre)) {
				rol.setNombre(filNombre);
			}
			
			String filDescripcion = requestParams.get("filDescripcion");
			if (!StringUtil.isEmpty(filDescripcion)) {
				rol.setDescripcion(filDescripcion);
			}
			
			String filModulo = requestParams.get("filModulo");
			if (!StringUtil.isEmpty(filModulo)) {
				rol.setModulo(new Modulo(Integer.parseInt(filModulo)));
			}
			
			Paginacion paginacion = DataTableUtil.getPaginacion(requestParams);
			Resultado<Rol> resultado = rolService.getRoles(rol, paginacion);
			Map<String, Object> responseMap = DataTableUtil.getResponseMap(requestParams, resultado);
			
			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (Exception e) {
			log.error("### error roles list ajax <- {}", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@GetMapping("/roles/{id}")
	public
	String getRol(Model model,
				@ModelAttribute("rolForm") Rol rolForm,
				@PathVariable("id") Integer rolId) {
		log.info("### get rol by id <- {}", rolForm);
		
		if (rolId == -1) {
			rolForm = new Rol();
		} else {
			rolForm = rolService.getRolById(rolId);
		}
		
		model.addAttribute("rolForm", rolForm);
		return "rolForm :: rolModal";
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/roles/guardar")
	public
	@ResponseBody
	ResponseMessage rolGuardar(@ModelAttribute("rolForm") Rol rolForm,
								BindingResult rolBinding) {
		log.info("### rol guardar <- {}", rolForm);
		try {
			if (rolBinding.hasErrors()) {
				return new ResponseMessage("ERROR", rolBinding.toString());
			}
			
			if (StringUtil.isEmpty(rolForm.getId())) {
				rolForm.setUsuarioCreacion(SecurityUtil.getUsuario());
				rolService.insertar(rolForm);
				return new ResponseMessage("SUCCESS", "Rol registrado");
			} else {
				rolForm.setUsuarioModificacion(SecurityUtil.getUsuario());
				rolService.actualizar(rolForm);
				return new ResponseMessage("SUCCESS", "Rol actualizado");
			}
		} catch (Exception e) {
			log.error("### error rol guardar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/roles/{id}/eliminar")
	public
	@ResponseBody
	ResponseMessage rolEliminar(@ModelAttribute("id") Integer rolId) {
		log.info("### rol eliminar por id <- {}", rolId);
		try {
			Rol rol = new Rol();
			rol.setId(rolId);
			rol.setUsuarioEliminacion(SecurityUtil.getUsuario());
			rolService.eliminar(rol);
			return new ResponseMessage("SUCCESS", "Rol eliminado");
		} catch (Exception e) {
			log.error("### error rol eliminar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
}
