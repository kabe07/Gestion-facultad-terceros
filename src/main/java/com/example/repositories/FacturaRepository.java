package com.example.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.Factura;
import com.example.models.Tercero;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {

	public List<Factura> findByTercero(Tercero tercero); 
	
	@EntityGraph(attributePaths = {"tercero", "items"})//Para esta consulta específica, cargá también esta relación.
    List<Factura> findAll();
}
