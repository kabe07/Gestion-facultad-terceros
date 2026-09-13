package com.example.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.models.Facultad;
import com.example.repositories.FacultadRepository;

@RestController
@RequestMapping("/api")
public class FacultadControllers {
 
	@Autowired
	private FacultadRepository facultadRepository;
	
	@GetMapping("/facultades")//le dice que ejecute el metodo(de abajo) cuando llamamos al http://localhost:9000/api/facultades
	public List<Facultad> getFacultadList(){
		return this.facultadRepository.findAll();
	}
	
	@PostMapping("/facultades")
	public Facultad createFacultad(@RequestBody Facultad facultad) {    
		return facultadRepository.saveAndFlush(facultad);
	}
	
	@PutMapping("/facultades/{id}")
	public Facultad updateFacultad(@PathVariable Long id, @RequestBody Facultad facultad) {
		facultad.setId(id);
		return facultadRepository.saveAndFlush(facultad);
	}
	@DeleteMapping("/facultades/{id}")
	public void deleteUser(@PathVariable Long id) {
		facultadRepository.deleteById(id);
		
	}
	
	@GetMapping("/facultades/{id}")
	public Facultad getFacultad(@PathVariable Long id) {
		return facultadRepository.findById(id).orElse(null);

	}
	
}
