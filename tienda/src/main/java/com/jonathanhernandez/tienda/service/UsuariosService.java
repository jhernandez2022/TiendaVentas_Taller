package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Usuario;

import java.util.List;

public interface UsuariosService {
    List<Usuario> listar();
    Usuario crear(Usuario usuario);
    Usuario actualizar(Integer codigoUsuario, Usuario usuario);
    Usuario buscarPorId(Integer codigoUsuario);
    void eliminar(Integer codigoUsuario);
}