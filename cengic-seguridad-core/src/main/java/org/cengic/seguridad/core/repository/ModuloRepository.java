package org.cengic.seguridad.core.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.UsuarioModulo;

@Mapper
public interface ModuloRepository {

	public void insertar(Modulo modulo) throws Exception;
	
	public void actualizar(Modulo modulo) throws Exception;
	
	public void eliminar(Modulo modulo) throws Exception;
	
	public Modulo getModuloById(Integer id);
	
	public List<Modulo> getModulos(
			@Param("modulo") Modulo modulo,
			@Param("paginacion") Paginacion paginacion);
	
	public List<Modulo> getModulosByUsuario(String usuario);
	
	public void insertarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public void actualizarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public void eliminarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public List<UsuarioModulo> getModulosByUsuarioId(Integer usuarioId);
	
}
