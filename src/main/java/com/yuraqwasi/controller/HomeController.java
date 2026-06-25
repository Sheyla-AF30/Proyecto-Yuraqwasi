package com.yuraqwasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.yuraqwasi.service.ClienteService;
import com.yuraqwasi.service.MenuService;
import com.yuraqwasi.service.PedidoService;

@Controller
public class HomeController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private MenuService menuService;

    @Autowired
    private PedidoService pedidoService;

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute(
                "totalClientes",
                clienteService.listarTodos().size());

        model.addAttribute(
                "totalMenus",
                menuService.listarTodos().size());

        model.addAttribute(
                "totalPedidos",
                pedidoService.listarTodos().size());
        
        model.addAttribute(
                "ventasTotales",
                pedidoService.obtenerVentasTotales());
        
        model.addAttribute(
                "ultimosPedidos",
                pedidoService.listarUltimosPedidos());

        return "index";
    }
}