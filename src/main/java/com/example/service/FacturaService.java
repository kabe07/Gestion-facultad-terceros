package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.example.models.Factura;
import com.example.models.Tercero;
import com.example.repositories.FacturaRepository;

import jakarta.validation.Valid;

@Validated
@Service
public class FacturaService {

		
		private final FacturaRepository facturaRepository;
		
		public FacturaService(FacturaRepository facturaRepository) {
			this.facturaRepository=facturaRepository;
		}
		
		public Factura crear(@Valid Factura factura) { 
			
			return facturaRepository.saveAndFlush(factura);
		}
		public List<Factura> verPorTercero(Tercero tercero){
			return facturaRepository.findByTercero(tercero);
		}
		
		public List<Factura> verTodas(){
			return facturaRepository.findAll();
		}
		
		public Factura obtenerFactura(Long id) {
			return facturaRepository.findById(id)
			.orElseThrow(()-> new RuntimeException("La factura no existe"));
		}
	
		public Factura actualizar(Long id,@Valid Factura factura) {
			facturaRepository.findById(id)
			.orElseThrow(()-> new RuntimeException("La factura no existe"));
			factura.setId(id);
			return facturaRepository.saveAndFlush(factura);
		}
		public void eliminar(Long id) {
			facturaRepository.findById(id)
			.orElseThrow(()-> new RuntimeException("La factura no existe"));
			facturaRepository.deleteById(id);
		}

	}


