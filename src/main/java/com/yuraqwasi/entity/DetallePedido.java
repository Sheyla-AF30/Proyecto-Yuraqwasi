package com.yuraqwasi.entity;

import java.math.BigDecimal;


import jakarta.persistence.*;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Integer idDetalle;

    @NotNull(message = "Ingrese la cantidad")
    @Min(value = 1,
         message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;
    
    @NotNull(message = "Ingrese el precio")
    @DecimalMin(value = "0.01",
    message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    @NotNull(message = "Subtotal inválido")
    private BigDecimal subtotal;

    @NotNull(message = "Seleccione un pedido")
    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @NotNull(message = "Seleccione un menú")
    @ManyToOne
    @JoinColumn(name = "id_menu")
    private Menu menu;

    public DetallePedido() {
    }

    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}