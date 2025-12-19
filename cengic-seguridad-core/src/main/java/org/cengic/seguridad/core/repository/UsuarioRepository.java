package org.cengic.seguridad.core.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Usuario;

@Mapper
public interface UsuarioRepository {

	public void insertar(Usuario usuario) throws Exception;
	
	public void actualizar(Usuario usuario) throws Exception;
	
	public void eliminar(Usuario usuario) throws Exception;
	
	public void actualizarContrasena(Usuario usuario) throws Exception;
	
	public void actualizarActivo(Usuario usuario) throws Exception;
	
	public Usuario getUsuarioByUsuario(String usuario);
	
	public Usuario getUsuarioByUsuarioAndModulo(@Param("usuario") String usuario, @Param("modulo") String modulo);
	
	public List<Usuario> getUsuarios(@Param("usuario") Usuario usuario, @Param("paginacion") Paginacion paginacion);
	
}
