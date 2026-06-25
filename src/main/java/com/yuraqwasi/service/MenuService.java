package com.yuraqwasi.service;

import java.util.List;

import com.yuraqwasi.entity.Menu;

public interface MenuService {

    List<Menu> listarTodos();

    Menu guardar(Menu menu);

    Menu buscarPorId(Integer id);

    void eliminar(Integer id);
    
    boolean existeNombre(String nombre);
}
