package com.yuraqwasi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuraqwasi.entity.Pedido;
import com.yuraqwasi.repository.PedidoRepository;
import com.yuraqwasi.service.PedidoService;
import com.yuraqwasi.repository.DetallePedidoRepository;
import java.math.BigDecimal;

@Service
public class PedidoServiceImpl
        implements PedidoService {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private DetallePedidoRepository detalleRepository;
    
    
    @Override
    public List<Pedido> listarTodos() {
        return repository.findByEstadoNot("ANULADO");
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return repository.save(pedido);
    }

    @Override
    public Pedido buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {

        Pedido pedido =
                repository.findById(id)
                          .orElse(null);

        if(pedido != null) {

            pedido.setEstado("ANULADO");

            repository.save(pedido);
        }
    }
    
    @Override
    public void actualizarTotal(Integer idPedido) {

        Pedido pedido =
                repository.findById(idPedido)
                          .orElse(null);

        if(pedido != null) {

            pedido.setTotal(
                detalleRepository.calcularTotalPedido(
                        idPedido));

            repository.save(pedido);
        }
    }
    @Override
    public BigDecimal obtenerVentasTotales() {

        return repository.obtenerVentasTotales();
    }
    
    @Override
    public List<Pedido> listarUltimosPedidos() {

        return repository.findTop5ByOrderByFechaPedidoDesc();
    }
    
}