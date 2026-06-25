package com.yuraqwasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.yuraqwasi.entity.Reservacion;
import com.yuraqwasi.service.ClienteService;
import com.yuraqwasi.service.ReservacionService;

@Controller
public class ReservacionController {

    @Autowired
    private ReservacionService servicio;

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/reservacion/lista")
    public String listado(Model model) {

        model.addAttribute(
                "reservaciones",
                servicio.listarTodos());

        return "reservacion/ListadoReservacion";
    }

    @GetMapping("/reservacion/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "reservacion",
                new Reservacion());

        model.addAttribute(
                "clientes",
                clienteService.listarTodos());

        return "reservacion/FormularioReservacion";
    }

    @PostMapping("/reservacion/grabar")
    public String grabar(Reservacion reservacion) {

        servicio.guardar(reservacion);

        return "redirect:/reservacion/lista";
    }

    @GetMapping("/reservacion/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute(
                "reservacion",
                servicio.buscarPorId(id));

        model.addAttribute(
                "clientes",
                clienteService.listarTodos());

        return "reservacion/FormularioReservacion";
    }

    @GetMapping("/reservacion/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id) {

        servicio.eliminar(id);

        return "redirect:/reservacion/lista";
    }
}