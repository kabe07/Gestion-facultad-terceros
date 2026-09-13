package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.example.models.Tercero;
import com.example.repositories.TerceroRepository;

import jakarta.validation.Valid;

@Validated
@Service
public class TerceroService {
	
	private final TerceroRepository terceroRepository;
	
	public TerceroService(TerceroRepository terceroRepository) {
		this.terceroRepository=terceroRepository;
	}
	
	public Tercero crear(@Valid Tercero tercero) { //Valido que tercero sea un argumento con los atributos minimos.
		if(terceroRepository.existsByCuit(tercero.getCuit())) throw new RuntimeException("El tercero ya existe");
		return terceroRepository.saveAndFlush(tercero);
	}
	public List<Tercero> verTodos(){
		return terceroRepository.findAll();
	}
	public Tercero obtenerUnTercero(Long id) {
		return terceroRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("El proveedor no existe"));
	}
	public Tercero actualizar(Long id,@Valid Tercero tercero) {
		terceroRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("El proveedor no existe"));
		tercero.setId(id);
		return terceroRepository.saveAndFlush(tercero);
	}
	public void eliminar(Long id) {
		terceroRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("El proveedor no existe"));
		terceroRepository.deleteById(id);
	}

}
