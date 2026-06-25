package com.yuraqwasi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yuraqwasi.entity.Cliente;

public interface ClienteRepository
        extends JpaRepository<Cliente, Integer> {

    List<Cliente> findByEstado(String estado);

boolean existsByDni(String dni);

boolean existsByCorreo(String correo);

}