package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.example.models.Facultad;
import com.example.repositories.FacultadRepository;

import jakarta.validation.Valid;

@Service
@Validated
public class FacultadService {
	
	private final FacultadRepository facultadRepository;
	
	public FacultadService(FacultadRepository facultadRepository) {
		this.facultadRepository=facultadRepository;
	}
	
	public List<Facultad> listarTodas(){
		return facultadRepository.findAll();
	}
	public Facultad crear(@Valid Facultad facultad) {

		if(facultadRepository.existsByCuit(facultad.getCuit())) throw new RuntimeException("La facultad que quiere crear ya existe con el mismo cuit");
		return facultadRepository.saveAndFlush(facultad);
	}
	public Facultad buscarPorId(Long id) {
		return facultadRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Facultad no encontrada"));
	}
	public Facultad actualizar(Long id,@Valid Facultad facultad) {
		facultadRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("Facultad inexistente"));
		//Nos aseguramos que la facultad exista en la base de datos. Para que Hibernate no interprete que es una facultad nueva y la guarde.		
		facultad.setId(id); //Una vez que nos aseguramos que existe, si guardamos los cambios.
		return facultadRepository.saveAndFlush(facultad);
	}
	public void eliminar(Long id) {
		facultadRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("Facultad inexistente, no puede eliminarse"));
		facultadRepository.deleteById(id);
	}

}
