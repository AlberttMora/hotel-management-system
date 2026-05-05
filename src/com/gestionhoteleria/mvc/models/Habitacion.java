package com.gestionhoteleria.mvc.models;

/**
 * Clase que representa una habitación dentro del hotel.
 * Contiene información como el nombre, capacidad y tarifa por noche.
 */
public class Habitacion {
	/** Identificador único de la habitación. */
	private int id;
	/** Nombre de la habitación. */
	private String nombre;
	/** Capacidad máxima de personas que puede alojar la habitación. */
	private int capacidad;
	/** Tarifa por noche de la habitación. */
	private double tarifa;
	/**
	 * Constructor completo de la habitación.
	 *
	 * @param id identificador de la habitación
	 * @param nombre nombre de la habitación
	 * @param capacidad capacidad máxima de personas
	 * @param tarifa costo por noche
	 */
	public Habitacion(int id, String nombre, int capacidad, double tarifa) {
		this.id = id;
		this.nombre = nombre;
		this.capacidad = capacidad;
		this.tarifa = tarifa;
	}
	/**
	 * Constructor sin ID.
	 * El ID puede asignarse posteriormente (por ejemplo en una lista).
	 *
	 * @param nombre nombre de la habitación
	 * @param capacidad capacidad máxima de personas
	 * @param tarifa costo por noche
	 */
	public Habitacion(String nombre, int capacidad, double tarifa) {
		this.nombre = nombre;
		this.capacidad = capacidad;
		this.tarifa = tarifa;
	}
	/**
	 * Obtiene el ID de la habitación.
	 *
	 * @return identificador de la habitación
	 */
	public int getId() {
		return id;
	}
	/**
	 * Establece el ID de la habitación.
	 *
	 * @param id identificador de la habitación
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * Obtiene el nombre de la habitación.
	 *
	 * @return nombre de la habitación
	 */
	public String getNombre() {
		return nombre;
	}
	/**
	 * Establece el nombre de la habitación.
	 *
	 * @param nombre nombre de la habitación
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Obtiene la capacidad de la habitación.
	 *
	 * @return cantidad máxima de personas
	 */
	public int getCapacidad() {
		return capacidad;
	}
	/**
	 * Establece la capacidad de la habitación.
	 *
	 * @param capacidad cantidad máxima de personas
	 */
	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}
	/**
	 * Obtiene la tarifa por noche de la habitación.
	 *
	 * @return tarifa por noche
	 */
	public double getTarifa() {
		return tarifa;
	}
	/**
	 * Establece la tarifa por noche de la habitación.
	 *
	 * @param tarifa costo por noche
	 */
	public void setTarifa(double tarifa) {
		this.tarifa = tarifa;
	}
	/**
	 * Retorna una representación en texto de la habitación.
	 * Se utiliza comúnmente en componentes como ComboBox.
	 *
	 * @return nombre y capacidad de la habitación
	 */
	@Override
	public String toString() {
		return nombre + " (Capacidad: " + capacidad + ")";
	}
}