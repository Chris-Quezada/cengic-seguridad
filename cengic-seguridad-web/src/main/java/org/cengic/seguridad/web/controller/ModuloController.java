package org.cengic.seguridad.web.controller;

import java.util.Map;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.service.ModuloService;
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
public class ModuloController {
	
	private static final Logger log = LoggerFactory.getLogger(ModuloController.class);

	@Autowired
	private ModuloService moduloService;
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@GetMapping("/modulos")
	public 
	String moduloPage(@ModelAttribute("moduloForm") Modulo moduloForm) {
		log.info("### modulos page ###");
		return "modulo";
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN', 'ACCESOS')")
	@PostMapping("/modulos/list/ajax")
	public
	@ResponseBody
	ResponseEntity<Map<String, Object>> moduloListAjax(@RequestParam Map<String, String> requestParams) {
		log.info("### modulos list ajax con params <- {}", requestParams);
		try {
			Modulo modulo = new Modulo();
			
			String filNombre = requestParams.get("filNombre");
			if (!StringUtil.isEmpty(filNombre)) {
				modulo.setNombre(filNombre);
			}
			
			String filDescripcion = requestParams.get("filDescripcion");
			if (!StringUtil.isEmpty(filDescripcion)) {
				modulo.setDescripcion(filDescripcion);
			}
			
			Paginacion paginacion = DataTableUtil.getPaginacion(requestParams);
			Resultado<Modulo> resultado = moduloService.getModulos(modulo, paginacion);
			Map<String, Object> responseMap = DataTableUtil.getResponseMap(requestParams, resultado);
			
			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (Exception e) {
			log.error("### error modulos list ajax <- {}", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@GetMapping("/modulos/{id}")
	public
	String getModulo(Model model,
					@ModelAttribute("moduloForm") Modulo moduloForm,
					@PathVariable("id") Integer moduloId) {
		log.info("### get modulo by id <- {}", moduloId);
		
		if (moduloId == -1) {
			moduloForm = new Modulo();
		} else {
			moduloForm = moduloService.getModuloById(moduloId);
		}
		
		model.addAttribute("moduloForm", moduloForm);
		return "moduloForm :: moduloModal";
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/modulos/guardar")
	public
	@ResponseBody
	ResponseMessage moduloGuardar(@ModelAttribute("moduloForm") Modulo moduloForm,
								BindingResult moduloBinding) {
		log.info("### modulo guardar <- {}", moduloForm);
		try {
			if (moduloBinding.hasErrors()) {
				return new ResponseMessage("ERROR", moduloBinding.toString());
			}
			
			if (StringUtil.isEmpty(moduloForm.getId())) {
				moduloForm.setUsuarioCreacion(SecurityUtil.getUsuario());
				moduloService.insertar(moduloForm);
				return new ResponseMessage("SUCCESS", "M\u00F3dulo registrado");
			} else {
				moduloForm.setUsuarioModificacion(SecurityUtil.getUsuario());
				moduloService.actualizar(moduloForm);
				return new ResponseMessage("SUCCESS", "M\u00F3dulo actualizado");
			}
		} catch (Exception e) {
			log.error("### error modulo guardar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
	@PreAuthorize("hasAnyAuthority('SYSADMIN', 'ADMIN')")
	@PostMapping("/modulos/{id}/eliminar")
	public
	@ResponseBody
	ResponseMessage moduloEliminar(@ModelAttribute("id") Integer moduloId) {
		log.info("### modulo eliminar por id <- {}", moduloId);
		try {
			Modulo modulo = new Modulo();
			modulo.setId(moduloId);
			modulo.setUsuarioEliminacion(SecurityUtil.getUsuario());
			moduloService.eliminar(modulo);
			return new ResponseMessage("SUCCESS", "M\u00F3dulo eliminado");
		} catch (Exception e) {
			log.error("### error modulo eliminar <- {}", e);
			return new ResponseMessage("ERROR", e.getMessage());
		}
	}
	
}
