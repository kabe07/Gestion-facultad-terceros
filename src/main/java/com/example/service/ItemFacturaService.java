package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.example.models.Factura;
import com.example.models.ItemFactura;

import com.example.repositories.ItemFacturaRepository;

import jakarta.validation.Valid;

@Service
@Validated
public class ItemFacturaService {

	private final ItemFacturaRepository itemFacturaRepository;
	
	public ItemFacturaService(ItemFacturaRepository itemFacturaRepository) {
		
		this.itemFacturaRepository=itemFacturaRepository;
	}
	
	public ItemFactura crear(@Valid ItemFactura item) {
		return itemFacturaRepository.saveAndFlush(item);
	}
	public List<ItemFactura> verTodos(Factura factura){
		return itemFacturaRepository.findByFactura(factura);
	}
	
	public ItemFactura actualizar(Long id,@Valid ItemFactura itemFactura) {
		itemFacturaRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("El item no existe"));
		itemFactura.setId_item(id);
		return itemFacturaRepository.saveAndFlush(itemFactura);
	}
	public void eliminar(Long id) {
		itemFacturaRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("El item no existe"));
		itemFacturaRepository.deleteById(id);
	}
	
}
