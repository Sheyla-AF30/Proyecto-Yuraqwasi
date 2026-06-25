package com.yuraqwasi.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.yuraqwasi.entity.Pedido;
import com.yuraqwasi.service.ClienteService;
import com.yuraqwasi.service.PedidoService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/pedido/lista")
    public String listado(Model model) {

        model.addAttribute(
                "pedidos",
                pedidoService.listarTodos());

        return "pedido/ListadoPedido";
    }

    @GetMapping("/pedido/nuevo")
    public String nuevo(Model model) {

        Pedido pedido = new Pedido();

        pedido.setFechaPedido(LocalDateTime.now());

        pedido.setEstado("PENDIENTE");

        pedido.setTotal(BigDecimal.ZERO);

        model.addAttribute("pedido", pedido);

        model.addAttribute(
                "clientes",
                clienteService.listarTodos());

        return "pedido/FormularioPedido";
    }

    @PostMapping("/pedido/grabar")
    public String grabar(
            @Valid Pedido pedido,
            BindingResult result,
            Model model) {

        if(result.hasErrors()) {

            model.addAttribute(
                    "clientes",
                    clienteService.listarTodos());

            return "pedido/FormularioPedido";
        }

        if(pedido.getIdPedido() == null) {

            pedido.setFechaPedido(
                    LocalDateTime.now());

            pedido.setEstado("PENDIENTE");

            pedido.setTotal(BigDecimal.ZERO);
        }

        pedidoService.guardar(pedido);

        return "redirect:/pedido/lista?success";
    }

    @GetMapping("/pedido/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute(
                "pedido",
                pedidoService.buscarPorId(id));

        model.addAttribute(
                "clientes",
                clienteService.listarTodos());

        return "pedido/FormularioPedido";
    }

    @GetMapping("/pedido/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id) {

        pedidoService.eliminar(id);

        return "redirect:/pedido/lista";
    }
}