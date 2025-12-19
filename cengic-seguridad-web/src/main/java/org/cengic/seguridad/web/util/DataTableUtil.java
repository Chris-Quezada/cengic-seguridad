package org.cengic.seguridad.web.util;

import java.util.HashMap;
import java.util.Map;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;

public class DataTableUtil {

	public static Paginacion getPaginacion(Map<String, String> params) {
		Paginacion paginacion = new Paginacion();
		paginacion.setCantidadPag(Integer.parseInt(params.get("length")));
		paginacion.setPagDesde(Integer.parseInt(params.get("start")));
		//paginacion.setColOrderBy(Integer.parseInt(params.get("order[0][column]")) == 0 ? Integer.parseInt(params.get("order[0][column]")) + 1 : Integer.parseInt(params.get("order[0][column]")));
		paginacion.setColOrderBy(Integer.parseInt(params.get("order[0][column]")));
		paginacion.setColOrderByDir(params.get("order[0][dir]"));
		return paginacion;
	}
	
	public static Map<String, Object> getResponseMap(Map<String, String> params, Resultado<?> resultado) {
		Map<String, Object> responseMap = new HashMap<>();
		responseMap.put("draw", params.get("draw"));
		responseMap.put("recordsTotal", resultado.getRows());
		responseMap.put("recordsFiltered", resultado.getRows());
		responseMap.put("data", resultado.getData());
		return responseMap;
	}
	
}
