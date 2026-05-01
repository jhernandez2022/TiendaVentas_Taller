package com.jonathanhernandez.tienda.repository;

import com.jonathanhernandez.tienda.entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {
}