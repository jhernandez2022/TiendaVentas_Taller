package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.DetalleVenta;

import java.util.List;

public interface DetalleVentaService {

    List<DetalleVenta> listar();

    DetalleVenta crear(DetalleVenta detalle);

    DetalleVenta actualizar(Integer id, DetalleVenta detalle);

    DetalleVenta buscarPorId(Integer id);

    void eliminar(Integer id);
}