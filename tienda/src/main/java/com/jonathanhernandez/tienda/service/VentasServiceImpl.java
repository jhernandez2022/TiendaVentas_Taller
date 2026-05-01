package com.jonathanhernandez.tienda.service;

import com.jonathanhernandez.tienda.entity.Ventas;
import com.jonathanhernandez.tienda.exception.ResourceNotFoundException;
import com.jonathanhernandez.tienda.repository.VentasRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentasServiceImpl implements VentasService {

    private final VentasRepository ventasRepository;

    public VentasServiceImpl(VentasRepository ventasRepository) {
        this.ventasRepository = ventasRepository;
    }

    @Override
    public List<Ventas> listar() {
        return ventasRepository.findAll();
    }

    @Override
    public Ventas crear(Ventas venta) {
        venta.setCodigoVenta(null);
        return ventasRepository.save(venta);
    }

    @Override
    public Ventas buscarPorId(Integer id) {
        return ventasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada: " + id));
    }

    @Override
    public Ventas actualizar(Integer id, Ventas venta) {
        Ventas existente = buscarPorId(id);

        existente.setFechaVenta(venta.getFechaVenta());
        existente.setTotal(venta.getTotal());
        existente.setEstado(venta.getEstado());
        existente.setCliente(venta.getCliente());
        existente.setUsuario(venta.getUsuario());

        return ventasRepository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!ventasRepository.existsById(id)) {
            throw new ResourceNotFoundException("Venta no encontrada: " + id);
        }
        ventasRepository.deleteById(id);
    }
}