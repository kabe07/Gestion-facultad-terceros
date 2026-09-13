package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.example.models.Pago;
import com.example.models.Tercero;
import com.example.repositories.PagoRepository;

@Service
@Validated
public class PagoService {

	private final PagoRepository pagoRepository;
	
	public PagoService(PagoRepository pagoRepository) {
		this.pagoRepository=pagoRepository;
	}
	
	public List<Pago> verTodosPorTercero(Tercero tercero){
		
		return pagoRepository.findByTercero(tercero);
	}
public List<Pago> verTodos(){
		
		return pagoRepository.findAll();
	}
	public Pago buscarUnPago(Long id) {
		return pagoRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("El pago no existe"));
				
	}
	public Pago crear(Pago pago) {
		return pagoRepository.saveAndFlush(pago);
	}
	public Pago actualizar(Long id, Pago pago) {
		pagoRepository.findById(id)
		.orElseThrow(()->new RuntimeException("El pago no existe"));
		pago.setId_pago(id);
		return pagoRepository.saveAndFlush(pago);
	}
	public void eliminar(Long id) {
		pagoRepository.findById(id)
		.orElseThrow(()->new RuntimeException("El pago no existe"));
		pagoRepository.deleteById(id);
	}
	
	
}
