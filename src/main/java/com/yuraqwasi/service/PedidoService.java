package com.yuraqwasi.service;

import java.util.List;
import java.math.BigDecimal;
import com.yuraqwasi.entity.Pedido;

public interface PedidoService {

    List<Pedido> listarTodos();

    Pedido guardar(Pedido pedido);

    Pedido buscarPorId(Integer id);

    void eliminar(Integer id);
    
    void actualizarTotal(Integer idPedido);
    
    BigDecimal obtenerVentasTotales();
    
    List<Pedido> listarUltimosPedidos();
    
}
