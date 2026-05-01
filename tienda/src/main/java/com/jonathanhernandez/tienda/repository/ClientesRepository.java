package com.jonathanhernandez.tienda.repository;

import com.jonathanhernandez.tienda.entity.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Integer> {
}