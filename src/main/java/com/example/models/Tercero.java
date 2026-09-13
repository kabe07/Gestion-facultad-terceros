package com.example.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="terceros")
public class Tercero {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY )
	@Column(name="id_tercero")
	private Long id;
	@NotBlank(message="El proveedor debe tener un nombre")
	@Column(name="nombre")
	private String nombre;
	@Column(name="cuitl")
	@NotBlank(message="El proveedor debe tener un CUIT")
	private String cuit;
	@Column(name="sitiva")
	private String sitiva;
	@Column(name="direccion")
	private String direccion;
	@Column(name="localidad")
	private String localidad;
	@Column(name="provincia")
	private String provincia;
	@Column(name="telefonos")
	private String telefonos;
	@Column(name="saldo_apertura")
	private Double saldo_apertura;
	@Column(name="tipo_saldo")
	private String tipo_saldo;
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCuit() {
		return cuit;
	}
	public void setCuit(String cuit) {
		this.cuit = cuit;
	}
	public String getSitiva() {
		return sitiva;
	}
	public void setSitiva(String sitiva) {
		this.sitiva = sitiva;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getLocalidad() {
		return localidad;
	}
	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}
	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
	public String getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}
	public Double getSaldo_apertura() {
		return saldo_apertura;
	}
	public void setSaldo_apertura(Double saldo_apertura) {
		this.saldo_apertura = saldo_apertura;
	}
	public String getTipo_saldo() {
		return tipo_saldo;
	}
	public void setTipo_saldo(String tipo_saldo) {
		this.tipo_saldo = tipo_saldo;
	}
	
	
}
