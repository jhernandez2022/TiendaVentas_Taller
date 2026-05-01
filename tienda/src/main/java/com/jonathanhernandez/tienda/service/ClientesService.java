package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Clientes;

import java.util.List;

public interface ClientesService {

    List<Clientes> listar();

    Clientes crear(Clientes cliente);

    Clientes actualizar(Integer dpi, Clientes cliente);

    Clientes buscarPorId(Integer dpi);

    void eliminar(Integer dpi);
}