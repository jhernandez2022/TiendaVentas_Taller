package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Productos;

import java.util.List;

public interface ProductosService {
    List<Productos> listar();
    Productos crear(Productos producto);
    Productos actualizar(Integer id, Productos producto);
    Productos buscarPorId(Integer id);
    void eliminar(Integer id);
}
