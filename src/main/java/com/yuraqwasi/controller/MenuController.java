package com.yuraqwasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.yuraqwasi.entity.Menu;
import com.yuraqwasi.service.MenuService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class MenuController {

    @Autowired
    private MenuService servicio;

    @GetMapping("/menu/lista")
    public String listado(Model model) {

        model.addAttribute(
                "menus",
                servicio.listarTodos());

        return "menu/ListadoMenu";
    }

    @GetMapping("/menu/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "menu",
                new Menu());

        return "menu/FormularioMenu";
    }

    @PostMapping("/menu/grabar")
    public String grabar(
            @Valid Menu menu,
            BindingResult result,
            Model model) {

        if(result.hasErrors()) {

            return "menu/FormularioMenu";
        }

        if(menu.getIdMenu() == null &&
           servicio.existeNombre(menu.getNombre())) {

            model.addAttribute(
                    "errorNombre",
                    "El menú ya se encuentra registrado");

            return "menu/FormularioMenu";
        }

        servicio.guardar(menu);

        return "redirect:/menu/lista?success";
    }
    
    @GetMapping("/menu/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute(
                "menu",
                servicio.buscarPorId(id));

        return "menu/FormularioMenu";
    }

    @GetMapping("/menu/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id) {

        servicio.eliminar(id);

        return "redirect:/menu/lista";
    }
}