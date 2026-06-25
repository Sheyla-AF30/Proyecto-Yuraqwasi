package com.yuraqwasi.service;

import java.util.List;

import com.yuraqwasi.entity.Cliente;

public interface ClienteService {

    List<Cliente> listarTodos();
    
    Cliente guardar(Cliente cliente);

    Cliente buscarPorId(Integer id);

    void eliminar(Integer id);
    
    boolean existeDni(String dni);
    
    boolean existeCorreo(String correo);

}