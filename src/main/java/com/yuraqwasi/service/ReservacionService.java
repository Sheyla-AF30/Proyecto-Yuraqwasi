package com.yuraqwasi.service;

import java.util.List;

import com.yuraqwasi.entity.Reservacion;

public interface ReservacionService {

    List<Reservacion> listarTodos();

    Reservacion guardar(Reservacion reservacion);

    Reservacion buscarPorId(Integer id);

    void eliminar(Integer id);
}
