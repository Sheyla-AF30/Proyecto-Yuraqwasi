package com.yuraqwasi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuraqwasi.entity.DetallePedido;
import com.yuraqwasi.repository.DetallePedidoRepository;
import com.yuraqwasi.service.DetallePedidoService;

@Service
public class DetallePedidoServiceImpl
        implements DetallePedidoService {

    @Autowired
    private DetallePedidoRepository repository;

    @Override
    public List<DetallePedido> listarTodos() {
        return repository.findAll();
    }

    @Override
    public DetallePedido guardar(DetallePedido detalle) {
        return repository.save(detalle);
    }

    @Override
    public DetallePedido buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
