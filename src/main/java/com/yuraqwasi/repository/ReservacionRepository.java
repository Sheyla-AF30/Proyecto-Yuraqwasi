package com.yuraqwasi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yuraqwasi.entity.Reservacion;

public interface ReservacionRepository
        extends JpaRepository<Reservacion, Integer> {

}
