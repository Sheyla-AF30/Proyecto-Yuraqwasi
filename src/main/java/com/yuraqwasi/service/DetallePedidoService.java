package com.yuraqwasi.service;

import java.util.List;

import com.yuraqwasi.entity.DetallePedido;

public interface DetallePedidoService {

    List<DetallePedido> listarTodos();

    DetallePedido guardar(DetallePedido detalle);

    DetallePedido buscarPorId(Integer id);

    void eliminar(Integer id);
}