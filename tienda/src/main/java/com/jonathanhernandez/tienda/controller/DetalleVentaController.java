package com.jonathanhernandez.tienda.controller;

import com.jonathanhernandez.tienda.entity.DetalleVenta;
import com.jonathanhernandez.tienda.service.DetalleVentaService;
import com.jonathanhernandez.tienda.service.ProductosService;
import com.jonathanhernandez.tienda.service.VentasService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/detalleventa")
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;
    private final ProductosService productosService;
    private final VentasService ventasService;

    public DetalleVentaController(DetalleVentaService detalleVentaService,
                                  ProductosService productosService,
                                  VentasService ventasService) {
        this.detalleVentaService = detalleVentaService;
        this.productosService = productosService;
        this.ventasService = ventasService;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("detalles", detalleVentaService.listar());
        return "detalleVenta";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("detalle", new DetalleVenta());
        model.addAttribute("productos", productosService.listar());
        model.addAttribute("ventas", ventasService.listar());
        return "detalleVenta-form";
    }

    // FORM EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("detalle", detalleVentaService.buscarPorId(id));
        model.addAttribute("productos", productosService.listar());
        model.addAttribute("ventas", ventasService.listar());
        return "detalleVenta-form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute DetalleVenta detalle) {

        if (detalle.getCodigoDetalleVenta() == null) {
            detalleVentaService.crear(detalle);
        } else {
            detalleVentaService.actualizar(detalle.getCodigoDetalleVenta(), detalle);
        }

        return "redirect:/api/detalleventa";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        detalleVentaService.eliminar(id);
        return "redirect:/api/detalleventa";
    }
}