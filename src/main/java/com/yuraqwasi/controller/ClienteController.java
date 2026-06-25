package com.yuraqwasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.yuraqwasi.entity.Cliente;
import com.yuraqwasi.service.ClienteService;

import jakarta.validation.Valid;

@Controller
public class ClienteController {

    @Autowired
    private ClienteService servicio;

    @GetMapping("/cliente/lista")
    public String listado(Model model) {

        model.addAttribute(
                "clientes",
                servicio.listarTodos());

        return "cliente/ListadoCliente";
    }

    @GetMapping("/cliente/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "cliente",
                new Cliente());

        return "cliente/FormularioCliente";
    }

    @PostMapping("/cliente/grabar")
    public String grabar(
            @Valid Cliente cliente,
            BindingResult result,
            Model model) {

        if(result.hasErrors()) {
            return "cliente/FormularioCliente";
        }

        if(cliente.getIdCliente() == null &&
           servicio.existeDni(cliente.getDni())) {

            model.addAttribute(
                    "errorDni",
                    "El DNI ya se encuentra registrado");

            return "cliente/FormularioCliente";
        }
        
        if(cliente.getIdCliente() == null &&
        		   servicio.existeCorreo(cliente.getCorreo())) {

        		    model.addAttribute(
        		            "errorCorreo",
        		            "El correo ya se encuentra registrado");

        		    return "cliente/FormularioCliente";
        		}

        servicio.guardar(cliente);

        return "redirect:/cliente/lista?success";
  
    }
    
    
    @GetMapping("/cliente/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute(
                "cliente",
                servicio.buscarPorId(id));

        return "cliente/FormularioCliente";
    }

    @GetMapping("/cliente/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id) {

        servicio.eliminar(id);

        return "redirect:/cliente/lista";
    }
}