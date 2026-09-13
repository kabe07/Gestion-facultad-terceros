package com.example.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotNull;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="facturas")
public class Factura {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_factura")
	private Long id;
	@Column(name="fecha_factura")
	private LocalDate fecha;
	@Column(name="numero")
	private Integer numero;
	@NotNull
	@JoinColumn(name="id_tercero")
	@ManyToOne
	private Tercero tercero;
	@OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true) 
    //orphanRemoval = true significa que si saco un ítem de la lista, también se borra de la base de datos
	//CascadeType.ALL significa que cuando guardo la factura, Hibernate también guarda sus items
	private List<ItemFactura> items;
	
	public Factura() {
		items= new ArrayList<ItemFactura>();
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public Tercero getTercero() {
		return tercero;
	}
	public void setTercero(Tercero tercero) {
		this.tercero = tercero;
	}
	public List<ItemFactura> getItems() {
		return items;
	}
	public void setItems(List<ItemFactura> items) {
		this.items = items;
	}
	
}
