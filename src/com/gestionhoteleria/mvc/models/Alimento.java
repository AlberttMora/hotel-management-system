package com.gestionhoteleria.mvc.models;

/**
 * Clase que representa un alimento dentro del sistema.
 * Contiene información básica como id, nombre y precio.
 */
public class Alimento {
	/** Identificador único del alimento. */
	private int id;
	/** Nombre del alimento. */
	private String nombre;
	/** Precio del alimento. */
	private double precio;
	/**
	 * Constructor completo del alimento.
	 *
	 * @param id identificador del alimento
	 * @param nombre nombre del alimento
	 * @param precio precio del alimento
	 */
	public Alimento(int id, String nombre, double precio) {
		this.id = id;
		this.nombre = nombre;
		this.precio = precio;
	}
	/**
	 * Constructor sin ID.
	 * El ID será asignado posteriormente (por ejemplo en una lista).
	 *
	 * @param nombre nombre del alimento
	 * @param precio precio del alimento
	 */
	public Alimento(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
	}
	/**
	 * Obtiene el ID del alimento.
	 *
	 * @return identificador del alimento
	 */
	public int getId() {
		return id;
	}
	/**
	 * Establece el ID del alimento.
	 *
	 * @param id identificador del alimento
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * Obtiene el nombre del alimento.
	 *
	 * @return nombre del alimento
	 */
	public String getNombre() {
		return nombre;
	}
	/**
	 * Establece el nombre del alimento.
	 *
	 * @param nombre nombre del alimento
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Obtiene el precio del alimento.
	 *
	 * @return precio del alimento
	 */
	public double getPrecio() {
		return precio;
	}
	/**
	 * Establece el precio del alimento.
	 *
	 * @param precio precio del alimento
	 */
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	/**
	 * Retorna una representación en texto del objeto alimento.
	 *
	 * @return cadena con los datos del alimento
	 */
	@Override
	public String toString() {
		return "Alimento [id=" + id + ", nombre=" + nombre + ", precio=" + precio + "]";
	}
}