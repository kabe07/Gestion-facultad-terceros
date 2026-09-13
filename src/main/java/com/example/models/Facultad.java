package com.example.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="facultad")
public class Facultad {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ID_FACULTAD")
	private Long id;
	@NotBlank(message="El nombre es obligatorio")
	@Column(name="NOMBRE")
	private String nombre;
	@NotBlank(message="La dirección es obligatoria")
	@Column(name="DIRECCION")
	private String direccion;
	@Column(name="CUIT")
	@NotBlank(message="El C.U.I.T. es obligatorio")
	private String cuit;
	@Column(name="SUCURSAL")
	private Integer sucursal;
	@Column(name="TELEFONOS")
	private String telefonos;
	@Column(name="EMAIL")
	private String correo;
	@Column(name="DEFECTO")
	private Boolean defecto;
	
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
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getCuit() {
		return cuit;
	}
	public void setCuit(String cuit) {
		this.cuit = cuit;
	}
	public Integer getSucursal() {
		return sucursal;
	}
	public void setSucursal(Integer sucursal) {
		this.sucursal = sucursal;
	}
	public String getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public Boolean getDefecto() {
		return defecto;
	}
	public void setDefecto(Boolean defecto) {
		this.defecto = defecto;
	}
	
}
