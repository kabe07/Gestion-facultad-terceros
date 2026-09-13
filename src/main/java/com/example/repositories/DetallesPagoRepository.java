package com.example.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.DetallesPago;

@Repository
public interface DetallesPagoRepository extends JpaRepository<DetallesPago, Long> {

}
