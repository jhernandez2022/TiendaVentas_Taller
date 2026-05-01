package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.DetalleVenta;
import com.jonathanhernandez.tienda.exception.ResourceNotFoundException;
import com.jonathanhernandez.tienda.repository.DetalleVentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;

    public DetalleVentaServiceImpl(DetalleVentaRepository detalleVentaRepository) {
        this.detalleVentaRepository = detalleVentaRepository;
    }

    @Override
    public List<DetalleVenta> listar() {
        return detalleVentaRepository.findAll();
    }

    @Override
    public DetalleVenta crear(DetalleVenta detalle) {
        detalle.setCodigoDetalleVenta(null); // importante para auto_increment
        return detalleVentaRepository.save(detalle);
    }

    @Override
    public DetalleVenta buscarPorId(Integer id) {
        return detalleVentaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Detalle no encontrado: " + id));
    }

    @Override
    public DetalleVenta actualizar(Integer id, DetalleVenta detalle) {
        DetalleVenta existente = buscarPorId(id);

        existente.setCantidad(detalle.getCantidad());
        existente.setPrecioUnitario(detalle.getPrecioUnitario());
        existente.setSubtotal(detalle.getSubtotal());
        existente.setProducto(detalle.getProducto());
        existente.setVenta(detalle.getVenta());

        return detalleVentaRepository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!detalleVentaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Detalle no encontrado: " + id);
        }
        detalleVentaRepository.deleteById(id);
    }
}