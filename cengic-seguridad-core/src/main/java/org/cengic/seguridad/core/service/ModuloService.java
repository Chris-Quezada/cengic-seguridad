package org.cengic.seguridad.core.service;

import java.util.List;

import org.cengic.seguridad.core.beans.Modulo;
import org.cengic.seguridad.core.beans.Paginacion;
import org.cengic.seguridad.core.beans.Resultado;
import org.cengic.seguridad.core.beans.UsuarioModulo;

public interface ModuloService {
	
	public void insertar(Modulo modulo) throws Exception;
	
	public void actualizar(Modulo modulo) throws Exception;
	
	public void eliminar(Modulo modulo) throws Exception;
	
	public Modulo getModuloById(Integer id);

	public Resultado<Modulo> getModulos(Modulo modulo, Paginacion paginacion);

	public void insertarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public void actualizarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public void eliminarUsuarioModulo(UsuarioModulo usuarioModulo) throws Exception;
	
	public List<UsuarioModulo> getModulosByUsuarioId(Integer usuarioId);
	
	public List<Modulo> getModulosByUsuario(String usuario);
	
}
