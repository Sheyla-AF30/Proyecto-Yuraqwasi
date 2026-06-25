package com.yuraqwasi.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yuraqwasi.entity.DetallePedido;

@Repository
public interface DetallePedidoRepository
extends JpaRepository<DetallePedido, Integer> {


@Query("""
    SELECT COALESCE(SUM(d.subtotal),0)
    FROM DetallePedido d
    WHERE d.pedido.idPedido = :idPedido
""")
BigDecimal calcularTotalPedido(
        @Param("idPedido")
        Integer idPedido);


}
