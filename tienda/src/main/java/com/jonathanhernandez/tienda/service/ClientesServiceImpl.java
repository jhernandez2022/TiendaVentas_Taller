package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Clientes;
import com.jonathanhernandez.tienda.exception.ResourceNotFoundException;
import com.jonathanhernandez.tienda.repository.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesServiceImpl implements ClientesService {

    private final ClientesRepository clientesRepository;

    public ClientesServiceImpl(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @Override
    public List<Clientes> listar() {
        return clientesRepository.findAll();
    }

    @Override
    public Clientes crear(Clientes cliente) {
        return clientesRepository.save(cliente);
    }

    @Override
    public Clientes buscarPorId(Integer dpi) {
        return clientesRepository.findById(dpi)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + dpi));
    }

    @Override
    public Clientes actualizar(Integer dpi, Clientes cliente) {
        Clientes existente = buscarPorId(dpi);

        existente.setNombreCliente(cliente.getNombreCliente());
        existente.setApellidoCliente(cliente.getApellidoCliente());
        existente.setDireccion(cliente.getDireccion());
        existente.setEstado(cliente.getEstado());

        return clientesRepository.save(existente);
    }

    @Override
    public void eliminar(Integer dpi) {
        if (!clientesRepository.existsById(dpi)) {
            throw new ResourceNotFoundException("Cliente no encontrado: " + dpi);
        }
        clientesRepository.deleteById(dpi);
    }
}