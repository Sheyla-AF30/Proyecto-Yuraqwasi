package com.yuraqwasi.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.yuraqwasi.entity.DetallePedido;
import com.yuraqwasi.service.DetallePedidoService;
import com.yuraqwasi.service.MenuService;
import com.yuraqwasi.service.PedidoService;

import jakarta.validation.Valid;

import com.yuraqwasi.entity.Menu;

@Controller
public class DetallePedidoController {

@Autowired
private DetallePedidoService detalleService;

@Autowired
private PedidoService pedidoService;

@Autowired
private MenuService menuService;

@GetMapping("/detallepedido/lista")
public String listado(Model model) {

    model.addAttribute(
            "detalles",
            detalleService.listarTodos());

    return "detallepedido/ListadoDetallePedido";
}

@GetMapping("/detallepedido/nuevo")
public String nuevo(Model model) {

    model.addAttribute(
            "detalle",
            new DetallePedido());

    model.addAttribute(
            "pedidos",
            pedidoService.listarTodos());

    model.addAttribute(
            "menus",
            menuService.listarTodos());

    return "detallepedido/FormularioDetallePedido";
}

@PostMapping("/detallepedido/grabar")
public String grabar(
@Valid DetallePedido detalle,
BindingResult result,
Model model) {

if(result.hasErrors()) {

    model.addAttribute(
            "pedidos",
            pedidoService.listarTodos());

    model.addAttribute(
            "menus",
            menuService.listarTodos());

    return "detallepedido/FormularioDetallePedido";
}

Menu menuSeleccionado =
        menuService.buscarPorId(
                detalle.getMenu().getIdMenu());

detalle.setPrecio(
        menuSeleccionado.getPrecio());

detalle.setSubtotal(
        detalle.getPrecio().multiply(
                java.math.BigDecimal.valueOf(
                        detalle.getCantidad())));

detalleService.guardar(detalle);

pedidoService.actualizarTotal(
        detalle.getPedido().getIdPedido());

return "redirect:/detallepedido/lista?success";

}


@GetMapping("/detallepedido/editar/{id}")
public String editar(
        @PathVariable Integer id,
        Model model) {

    model.addAttribute(
            "detalle",
            detalleService.buscarPorId(id));

    model.addAttribute(
            "pedidos",
            pedidoService.listarTodos());

    model.addAttribute(
            "menus",
            menuService.listarTodos());

    return "detallepedido/FormularioDetallePedido";
}

@GetMapping("/detallepedido/eliminar/{id}")
public String eliminar(
        @PathVariable Integer id) {

    DetallePedido detalle =
            detalleService.buscarPorId(id);

    detalleService.eliminar(id);

    pedidoService.actualizarTotal(
            detalle.getPedido().getIdPedido());

    return "redirect:/detallepedido/lista";
}


}
