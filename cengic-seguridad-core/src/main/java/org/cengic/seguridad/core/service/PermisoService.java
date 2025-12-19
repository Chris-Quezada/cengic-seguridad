package org.cengic.seguridad.core.service;


import java.util.List;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.UsuarioPermiso;

public interface PermisoService {

	public void insertar(Permiso permiso) throws Exception;
	
	public void actualizar(Permiso permiso) throws Exception;
	
	public void eliminar(Permiso permiso) throws Exception;
	
	public Permiso getPermisoById(Integer id);
	
	public Permiso getPermisoByCodigo(String codigo);
	
	public Resultado<Permiso> getPermisos(Permiso permiso, Paginacion paginacion);

	public List<Permiso> getPermisosByModuloIdUsuarioId(Integer moduloId, Integer usuarioId);
	
	public List<Permiso> getPermisosByModuloUsuario(String modulo, String usuario);

	public void insertarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception;
	
	public void eliminarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception;
	
}
