package com.cmc.repaso.entidades;

public class Producto {
	private String nombre;
	private double precio;
	
	public Producto(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
		if(precio < 0) {
			precio = precio/-1;
		}else {
			this.precio = precio;
		}
		
	}
	public double calcularPrecioPromo(double descuento) {
		return this.precio *(1 - descuento/100);
		
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}

}
