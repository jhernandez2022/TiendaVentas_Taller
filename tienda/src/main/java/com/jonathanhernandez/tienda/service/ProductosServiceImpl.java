package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Productos;
import com.jonathanhernandez.tienda.exception.ResourceNotFoundException;
import com.jonathanhernandez.tienda.repository.ProductosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosServiceImpl implements ProductosService {

    private final ProductosRepository productosRepository;

    public ProductosServiceImpl(ProductosRepository productosRepository) {
        this.productosRepository = productosRepository;
    }

    @Override
    public List<Productos> listar() {
        return productosRepository.findAll();
    }

    @Override
    public Productos crear(Productos producto) {
        producto.setCodigoProducto(null); // importante
        return productosRepository.save(producto);
    }

    @Override
    public Productos buscarPorId(Integer id) {
        return productosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + id));
    }

    @Override
    public Productos actualizar(Integer id, Productos producto) {
        Productos existente = buscarPorId(id);

        existente.setNombreProducto(producto.getNombreProducto());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());
        existente.setEstado(producto.getEstado());

        return productosRepository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!productosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado: " + id);
        }
        productosRepository.deleteById(id);
    }
}