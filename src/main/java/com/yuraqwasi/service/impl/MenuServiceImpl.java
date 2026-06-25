
package com.yuraqwasi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuraqwasi.entity.Menu;
import com.yuraqwasi.repository.MenuRepository;
import com.yuraqwasi.service.MenuService;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository repository;

    @Override
    public List<Menu> listarTodos() {
        return repository.findByEstado("A");
    }

    @Override
    public Menu guardar(Menu menu) {
        return repository.save(menu);
    }

    @Override
    public Menu buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {

        Menu menu = repository.findById(id).orElse(null);

        if(menu != null) {

            menu.setEstado("I");

            repository.save(menu);
        }
    }
    
    @Override
    public boolean existeNombre(String nombre) {

        return repository.existsByNombre(nombre);

    }
}