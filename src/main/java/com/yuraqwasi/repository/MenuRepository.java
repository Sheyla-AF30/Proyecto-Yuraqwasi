package com.yuraqwasi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yuraqwasi.entity.Menu;

public interface MenuRepository
        extends JpaRepository<Menu, Integer> {

    List<Menu> findByEstado(String estado);
    
    boolean existsByNombre(String nombre);

}