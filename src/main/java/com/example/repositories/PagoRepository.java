package com.example.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.Pago;
import com.example.models.Tercero;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

	public List<Pago> findByTercero(Tercero tercero);
}
