package com.yuraqwasi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuraqwasi.entity.Reservacion;
import com.yuraqwasi.repository.ReservacionRepository;
import com.yuraqwasi.service.ReservacionService;

@Service
public class ReservacionServiceImpl
        implements ReservacionService {

    @Autowired
    private ReservacionRepository repository;

    @Override
    public List<Reservacion> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Reservacion guardar(Reservacion reservacion) {
        return repository.save(reservacion);
    }

    @Override
    public Reservacion buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}