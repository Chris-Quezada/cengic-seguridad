package org.cengic.seguridad.core.service;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Rol;

public interface RolService {

	public void insertar(Rol rol) throws Exception;
	
	public void actualizar(Rol rol) throws Exception;
	
	public void eliminar(Rol rol) throws Exception;
	
	public Rol getRolById(Integer id);
	
	public Resultado<Rol> getRoles(Rol rol, Paginacion paginacion); 
	
}
