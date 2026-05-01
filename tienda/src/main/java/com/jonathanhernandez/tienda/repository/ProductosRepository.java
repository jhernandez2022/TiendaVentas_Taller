package com.jonathanhernandez.tienda.repository;

import com.jonathanhernandez.tienda.entity.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos, Integer> {
}