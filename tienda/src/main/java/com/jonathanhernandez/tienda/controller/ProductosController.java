package com.jonathanhernandez.tienda.controller;

import com.jonathanhernandez.tienda.entity.Productos;
import com.jonathanhernandez.tienda.service.ProductosService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/producto")
public class ProductosController {

    private final ProductosService productosService;

    public ProductosController(ProductosService productosService) {
        this.productosService = productosService;
    }

    // LISTA
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productosService.listar());
        return "producto";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("producto", new Productos());
        return "producto-form";
    }

    // FORM EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("producto", productosService.buscarPorId(id));
        return "producto-form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Productos producto) {

        if (producto.getCodigoProducto() == null) {
            productosService.crear(producto);
        } else {
            productosService.actualizar(producto.getCodigoProducto(), producto);
        }

        return "redirect:/api/producto";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        productosService.eliminar(id);
        return "redirect:/api/producto";
    }
}