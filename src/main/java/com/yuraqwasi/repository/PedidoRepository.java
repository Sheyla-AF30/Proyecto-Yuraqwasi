package com.yuraqwasi.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.yuraqwasi.entity.Pedido;

public interface PedidoRepository
        extends JpaRepository<Pedido, Integer> {

    @Query("""
           SELECT COALESCE(SUM(p.total),0)
           FROM Pedido p
           """)
    BigDecimal obtenerVentasTotales();
    
    List<Pedido> findByEstadoNot(String estado);
    
    List<Pedido> findTop5ByOrderByFechaPedidoDesc();

}

