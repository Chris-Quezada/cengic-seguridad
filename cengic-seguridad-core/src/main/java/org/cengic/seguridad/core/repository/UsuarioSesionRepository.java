package org.cengic.seguridad.core.repository;

import org.apache.ibatis.annotations.Mapper;
import org.cengic.seguridad.core.beans.UsuarioSesion;

@Mapper
public interface UsuarioSesionRepository {

	public void insertar(UsuarioSesion usuarioSesion) throws Exception;
	
}
