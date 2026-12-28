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

import com.example.models.Tercero;
import com.example.repositories.TerceroRepository;

@RestController
@RequestMapping("/api/terceros")
public class TerceroControllers {

	@Autowired
	TerceroRepository terceroRepository;
	
	@GetMapping
	public List<Tercero> getTerceroList(){
		return terceroRepository.findAll();
	}
	
	@PostMapping
	public Tercero postTercero(@RequestBody Tercero tercero) {
		return terceroRepository.save(tercero);
	}
	
	@PutMapping("/{id}")
	public Tercero updateTercero(@PathVariable Long id, @RequestBody Tercero tercero) {
		tercero.setId(id);
		return terceroRepository.saveAndFlush(tercero);
	}
	
	@DeleteMapping("/{id}")
	public void deleteTercero(@PathVariable Long id) {
		terceroRepository.deleteById(id);
		
	}
	@GetMapping("/{id}")
	public Tercero getTercero(@PathVariable Long id) {
		return terceroRepository.findById(id).orElse(null);
	}
	
}
