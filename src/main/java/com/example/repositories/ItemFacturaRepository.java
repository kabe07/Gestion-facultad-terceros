package com.example.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.Factura;
import com.example.models.ItemFactura;

@Repository
public interface ItemFacturaRepository extends JpaRepository<ItemFactura, Long> {

	public List<ItemFactura> findByFactura(Factura factura);
}
