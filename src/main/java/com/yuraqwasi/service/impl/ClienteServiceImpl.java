package com.yuraqwasi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuraqwasi.entity.Cliente;
import com.yuraqwasi.repository.ClienteRepository;
import com.yuraqwasi.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Override
    public List<Cliente> listarTodos() {
        return repository.findByEstado("A");
    }
    
    @Override
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    
    @Override
    public void eliminar(Integer id) {

        Cliente cliente =
                repository.findById(id).orElse(null);

        if(cliente != null) {

            cliente.setEstado("I");

            repository.save(cliente);
        }
    }
    
    
    @Override
    public boolean existeDni(String dni) {

        return repository.existsByDni(dni);

    }
    
    @Override
    public boolean existeCorreo(String correo) {

        return repository.existsByCorreo(correo);
    }
}