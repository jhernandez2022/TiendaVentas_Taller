package com.jonathanhernandez.tienda.repository;

import com.jonathanhernandez.tienda.entity.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentasRepository extends JpaRepository<Ventas, Integer> {
}