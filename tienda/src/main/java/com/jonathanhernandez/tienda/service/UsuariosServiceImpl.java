package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Usuario;
import com.jonathanhernandez.tienda.exception.ResourceNotFoundException;
import com.jonathanhernandez.tienda.repository.UsuariosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuariosServiceImpl implements UsuariosService {

    private final UsuariosRepository usuariosRepository;

    public UsuariosServiceImpl(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    @Override
    public List<Usuario> listar() {
        return usuariosRepository.findAll();
    }

    @Override
    public Usuario crear(Usuario usuario) {
        usuario.setCodigoUsuario(null); // importante
        return usuariosRepository.save(usuario);
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        return usuariosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + id));
    }

    @Override
    public Usuario actualizar(Integer id, Usuario usuario) {
        Usuario existente = buscarPorId(id);

        existente.setUsername(usuario.getUsername());
        existente.setPassword(usuario.getPassword());
        existente.setEmail(usuario.getEmail());
        existente.setRol(usuario.getRol());
        existente.setEstado(usuario.getEstado());

        return usuariosRepository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!usuariosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado: " + id);
        }

        usuariosRepository.deleteById(id);
    }
}