package org.cengic.seguridad.core.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Rol;

@Mapper
public interface RolRepository {
	
	public void insertar(Rol rol) throws Exception;
	
	public void actualizar(Rol rol) throws Exception;
	
	public void eliminar(Rol rol) throws Exception;
	
	public Rol getRolById(Integer id);
	
	public Rol getRolByModuloUsuario(@Param("modulo") String modulo, @Param("usuario") String usuario);
	
	public List<Rol> getRoles(
			@Param("rol") Rol rol,
			@Param("paginacion") Paginacion paginacion);

}
