package com.jonathanhernandez.tienda.controller;

import com.jonathanhernandez.tienda.entity.Ventas;
import com.jonathanhernandez.tienda.service.ClientesService;
import com.jonathanhernandez.tienda.service.UsuariosService;
import com.jonathanhernandez.tienda.service.VentasService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/ventas")
public class VentasController {

    private final VentasService ventasService;
    private final ClientesService clientesService;
    private final UsuariosService usuariosService;

    public VentasController(VentasService ventasService,
                            ClientesService clientesService,
                            UsuariosService usuariosService) {
        this.ventasService = ventasService;
        this.clientesService = clientesService;
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ventas", ventasService.listar());
        return "ventas";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("venta", new Ventas());
        model.addAttribute("clientes", clientesService.listar());
        model.addAttribute("usuarios", usuariosService.listar());
        return "venta-form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("venta", ventasService.buscarPorId(id));
        model.addAttribute("clientes", clientesService.listar());
        model.addAttribute("usuarios", usuariosService.listar());
        return "venta-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Ventas venta) {

        if (venta.getCodigoVenta() == null) {
            ventasService.crear(venta);
        } else {
            ventasService.actualizar(venta.getCodigoVenta(), venta);
        }

        return "redirect:/api/ventas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        ventasService.eliminar(id);
        return "redirect:/api/ventas";
    }
}