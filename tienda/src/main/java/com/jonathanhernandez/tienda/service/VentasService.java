package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Ventas;

import java.util.List;

public interface VentasService {

    List<Ventas> listar();

    Ventas crear(Ventas venta);

    Ventas actualizar(Integer id, Ventas venta);

    Ventas buscarPorId(Integer id);

    void eliminar(Integer id);
}