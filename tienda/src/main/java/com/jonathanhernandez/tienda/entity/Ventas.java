package com.jonathanhernandez.tienda.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

@Entity
@Table(name = "ventas")
public class Ventas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_venta")
    private Integer codigoVenta;

    @NotNull(message = "La fecha es obligatoria")
    @Column(name = "fecha_venta", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaVenta;

    @NotNull(message = "El total es obligatorio")
    @Column(name = "total", nullable = false)
    private Double total;

    @Column(name = "estado")
    private Integer estado;

    // RELACIÓN CON CLIENTES
    @ManyToOne
    @JoinColumn(name = "clientes_dpi_cliente", nullable = false)
    private Clientes cliente;

    // RELACIÓN CON USUARIOS
    @ManyToOne
    @JoinColumn(name = "usuarios_codigo_usuario", nullable = false)
    private Usuario usuario;

    // GETTERS Y SETTERS

    public Integer getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(Integer codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public Date getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(Date fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public Clientes getCliente() {
        return cliente;
    }

    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}