package org.cengic.seguridad.web.controller;

import java.util.Map;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.service.PermisoService;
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
public class PermisoController {
	
	private static final Logger log = LoggerFactory.getLogger(PermisoController.class);
	
	@Autowired
	private PermisoService permisoService;
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@GetMapping("/permisos")
	public
	String permisoPage(@ModelAttribute("permisoForm") Permiso permiso) {
		log.info("### permiso page ###");
		return "permiso";
	}
	
//	YA ESTA =============
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/permisos/list/ajax")
	public
	@ResponseBody
	ResponseEntity<Map<String, Object>> rolListAjax(@RequestParam Map<String, String> requestParams) {
		log.info("### permisos list ajax con params <- {}", requestParams);
		try {
			Permiso permiso = new Permiso();
			
			String filCodigo = requestParams.get("filCodigo");
			if (!StringUtil.isEmpty(filCodigo)) {
				permiso.setCodigo(filCodigo);
			}
			
			String filNombre = requestParams.get("filNombre");
			if (!StringUtil.isEmpty(filNombre)) {
				permiso.setNombre(filNombre);
			}
			
			String filModulo = requestParams.get("filModulo");
			if (!StringUtil.isEmpty(filModulo)) {
				permiso.setModulo(new Modulo(Integer.parseInt(filModulo)));
			}
			
			Paginacion paginacion = DataTableUtil.getPaginacion(requestParams);
			Resultado<Permiso> resultado = permisoService.getPermisos(permiso, paginacion);
			Map<String, Object> responseMap = DataTableUtil.getResponseMap(requestParams, resultado);
			
			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (Exception e) {
			log.error("### error permisos list ajax <- {}", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@GetMapping("/permisos/{id}")
	public
	String getPermiso(Model model,
					@ModelAttribute("permisoForm") Permiso permisoForm,
					@PathVariable("id") Integer permisoId) {
		log.info("### get permiso by id <- {}", permisoForm);
		
		if (permisoId == -1) {
			permisoForm = new Permiso();
		} else {
			permisoForm = permisoService.getPermisoById(permisoId);
		}
		
		model.addAttribute("permisoForm", permisoForm);
		return "permisoForm :: permisoModal";
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/permisos/guardar")
	public
	@ResponseBody
	ResponseMessage permisoGuardar(@ModelAttribute("permisoForm") Permiso permisoForm,
								BindingResult permisoBinding) {
		log.info("### permiso guardar <- {}", permisoForm);
		try {
			if (permisoBinding.hasErrors()) {
				return new ResponseMessage("ERROR", permisoBinding.toString());
			}
			
			Permiso nuevoPermiso = permisoService.getPermisoByCodigo(permisoForm.getCodigo());
			
			if (StringUtil.isEmpty(permisoForm.getId())) {
				if (!StringUtil.isEmpty(nuevoPermiso)) {
					return new ResponseMessage("EXIST", "El C\u00F3digo ingresado ya existe. Modificar el nombre y generar otro.");
				}
				
				permisoForm.setUsuarioCreacion(SecurityUtil.getUsuario());
				permisoService.insertar(permisoForm);
				return new ResponseMessage("SUCCESS", "Permiso registrado");
			} else {
				Permiso actualPermiso = permisoService.getPermisoById(permisoForm.getId());
				if (!StringUtil.isEmpty(nuevoPermiso) && !actualPermiso.getCodigo().equals(nuevoPermiso.getCodigo())) {
					return new ResponseMessage("EXIST", "El C\u00F3digo ingresado ya existe. Modificar el nombre y generar otro.");
				}
				
				permisoForm.setUsuarioModificacion(SecurityUtil.getUsuario());
				permisoService.actualizar(permisoForm);
				return new ResponseMessage("SUCCESS", "Permiso actualizado");
			}
		} catch (Exception e) {
			log.error("### error permiso guardar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}

	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/permisos/{id}/eliminar")
	public
	@ResponseBody
	ResponseMessage permisoEliminar(@ModelAttribute("id") Integer permisoId) {
		log.info("### permiso eliminar por id <- {}", permisoId);
		try {
			Permiso permiso = new Permiso();
			permiso.setId(permisoId);
			permiso.setUsuarioEliminacion(SecurityUtil.getUsuario());
			permisoService.eliminar(permiso);
			return new ResponseMessage("SUCCESS", "Permiso eliminado");
		} catch (Exception e) {
			log.error("### error permiso eliminar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
}
