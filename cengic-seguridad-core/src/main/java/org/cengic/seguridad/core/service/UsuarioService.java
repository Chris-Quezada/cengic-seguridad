package org.cengic.seguridad.core.service;

import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.Usuario;

public interface UsuarioService {
	
	public void insertar(Usuario usuario) throws Exception;
	
	public void actualizar(Usuario usuario) throws Exception;
	
	public void eliminar(Usuario usuario) throws Exception;

	public void actualizarContrasena(Usuario usuario) throws Exception;
	
	public void actualizarActivo(Usuario usuario) throws Exception;
	
	public Usuario getUsuario(String usuario);
	
	public Usuario getUsuarioByUsuarioAndModulo(String usuario, String modulo);
	
	public Resultado<Usuario> getUsuarios(Usuario usuario, Paginacion paginacion);
	
}
