package com.gestionhoteleria.mvc.models;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * Clase que representa una reservación en el sistema hotelero.
 * Contiene la información del cliente, habitación, fechas de estadía,
 * cantidad de personas y alimentos consumidos.
 */
public class Reservacion {
	/** Identificador único de la reservación. */
	private int id;
	/** Habitación asociada a la reservación. */
	private Habitacion habitacion;
	/** Nombre del cliente que realiza la reservación. */
	private String nombreCliente;
	/** Fecha de entrada (check-in). */
	private Date fechaEntrada;
	/** Fecha de salida (check-out). */
	private Date fechaSalida;
	/** Cantidad de personas hospedadas. */
	private int cantPersonas;
	/** Lista de alimentos consumidos durante la estadía. */
	private ListaAlimentos alimentos;
	/**
	 * Constructor completo de la reservación.
	 *
	 * @param id identificador de la reservación
	 * @param habitacion habitación seleccionada
	 * @param nombreCliente nombre del cliente
	 * @param fechaEntrada fecha de entrada
	 * @param fechaSalida fecha de salida
	 * @param cantPersonas cantidad de personas
	 */
	public Reservacion(int id, Habitacion habitacion, String nombreCliente, Date fechaEntrada, Date fechaSalida,
			int cantPersonas) {
		this.id = id;
		this.habitacion = habitacion;
		this.nombreCliente = nombreCliente;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.cantPersonas = cantPersonas;
		this.alimentos = new ListaAlimentos(); // Inicialización automática de alimentos
	}
	/**
	 * Constructor sin ID.
	 * El ID se asigna posteriormente (por ejemplo en una lista).
	 *
	 * @param habitacion habitación seleccionada
	 * @param nombreCliente nombre del cliente
	 * @param fechaEntrada fecha de entrada
	 * @param fechaSalida fecha de salida
	 * @param cantPersonas cantidad de personas
	 */
	public Reservacion(Habitacion habitacion, String nombreCliente, Date fechaEntrada, Date fechaSalida,
			int cantPersonas) {
		this.habitacion = habitacion;
		this.nombreCliente = nombreCliente;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.cantPersonas = cantPersonas;
		this.alimentos = new ListaAlimentos();
	}
	/**
	 * Obtiene el ID de la reservación.
	 *
	 * @return identificador de la reservación
	 */
	public int getId() {
		return id;
	}
	/**
	 * Establece el ID de la reservación.
	 *
	 * @param id identificador de la reservación
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * Obtiene la habitación asociada.
	 *
	 * @return habitación
	 */
	public Habitacion getHabitacion() {
		return habitacion;
	}
	/**
	 * Establece la habitación de la reservación.
	 *
	 * @param habitacion habitación seleccionada
	 */
	public void setHabitacion(Habitacion habitacion) {
		this.habitacion = habitacion;
	}
	/**
	 * Obtiene el nombre del cliente.
	 *
	 * @return nombre del cliente
	 */
	public String getNombreCliente() {
		return nombreCliente;
	}
	/**
	 * Establece el nombre del cliente.
	 *
	 * @param nombreCliente nombre del cliente
	 */
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	/**
	 * Obtiene la fecha de entrada.
	 *
	 * @return fecha de entrada
	 */
	public Date getFechaEntrada() {
		return fechaEntrada;
	}
	/**
	 * Establece la fecha de entrada.
	 *
	 * @param fechaEntrada fecha de entrada
	 */
	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	/**
	 * Obtiene la fecha de salida.
	 *
	 * @return fecha de salida
	 */
	public Date getFechaSalida() {
		return fechaSalida;
	}
	/**
	 * Establece la fecha de salida.
	 *
	 * @param fechaSalida fecha de salida
	 */
	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}
	/**
	 * Obtiene la cantidad de personas.
	 *
	 * @return cantidad de personas
	 */
	public int getCantPersonas() {
		return cantPersonas;
	}
	/**
	 * Establece la cantidad de personas.
	 *
	 * @param cantPersonas cantidad de personas
	 */
	public void setCantPersonas(int cantPersonas) {
		this.cantPersonas = cantPersonas;
	}
	/**
	 * Obtiene la lista de alimentos consumidos.
	 *
	 * @return lista de alimentos
	 */
	public ListaAlimentos getAlimentos() {
		return alimentos;
	}
	/**
	 * Establece la lista de alimentos.
	 *
	 * @param alimentos lista de alimentos
	 */
	public void setAlimentos(ListaAlimentos alimentos) {
		this.alimentos = alimentos;
	}
	/**
	 * Calcula la cantidad de noches entre la fecha de entrada y salida.
	 * Utiliza milisegundos convertidos a días.
	 *
	 * @return cantidad de noches de la reservación
	 */
	public int getCantNoches() {
		long diferencia = fechaSalida.getTime() - fechaEntrada.getTime();
		return (int) TimeUnit.DAYS.convert(diferencia, TimeUnit.MILLISECONDS);
	}
	/**
	 * Retorna una representación en texto de la reservación.
	 *
	 * @return cadena con los datos de la reservación
	 */
	@Override
	public String toString() {
		return "Reservacion [id=" + id + ", habitacion=" + habitacion + ", nombreCliente=" + nombreCliente
				+ ", fechaEntrada=" + fechaEntrada + ", fechaSalida=" + fechaSalida + ", cantPersonas=" + cantPersonas
				+ ", alimentos=" + alimentos + "]";
	}
}