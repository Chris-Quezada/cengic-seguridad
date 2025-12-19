package org.cengic.seguridad.core.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Permiso;
import org.cengic.seguridad.core.beans.UsuarioPermiso;

@Mapper
public interface PermisoRepository {

	public void insertar(Permiso permiso) throws Exception;
	
	public void actualizar(Permiso permiso) throws Exception;
	
	public void eliminar(Permiso permiso) throws Exception;
	
	public Permiso getPermisoById(Integer id);
	
	public Permiso getPermisoByCodigo(String codigo);
	
	public List<Permiso> getPermisos(
			@Param("permiso") Permiso permiso,
			@Param("paginacion") Paginacion paginacion);

	public List<Permiso> getPermisosByModuloIdUsuarioId(
			@Param("moduloId") Integer moduloId,
			@Param("usuarioId") Integer usuarioId);
	
	public List<Permiso> getPermisosByModuloUsuario(
			@Param("modulo") String modulo,
			@Param("usuario") String usuario);

	public void insertarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception;
	
	public void eliminarUsuarioPermiso(UsuarioPermiso usuarioPermiso) throws Exception;
	
}
