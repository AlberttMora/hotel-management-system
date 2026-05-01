package com.gestionhoteleria.mvc.models;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Reservacion {
	private int id;
	private Habitacion habitacion;
	private String nombreCliente;
	private Date fechaEntrada;
	private Date fechaSalida;
	private int cantPersonas;
	private ListaAlimentos alimentos;

	public Reservacion(int id, Habitacion habitacion, String nombreCliente, Date fechaEntrada, Date fechaSalida,
			int cantPersonas) { //[AM] ya no recibe la lista, se inicializa
		this.id = id;
		this.habitacion = habitacion;
		this.nombreCliente = nombreCliente;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.cantPersonas = cantPersonas;
		this.alimentos = new ListaAlimentos();
	}

	public Reservacion(Habitacion habitacion, String nombreCliente, Date fechaEntrada, Date fechaSalida,
			int cantPersonas) {
		this.habitacion = habitacion;
		this.nombreCliente = nombreCliente;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.cantPersonas = cantPersonas;
		this.alimentos = new ListaAlimentos();
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Habitacion getHabitacion() {
		return habitacion;
	}

	public void setHabitacion(Habitacion habitacion) {
		this.habitacion = habitacion;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Date getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public Date getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public int getCantPersonas() {
		return cantPersonas;
	}

	public void setCantPersonas(int cantPersonas) {
		this.cantPersonas = cantPersonas;
	}

	public ListaAlimentos getAlimentos() {
		return alimentos;
	}

	public void setAlimentos(ListaAlimentos alimentos) {
		this.alimentos = alimentos;
	}

	public int getCantNoches() {
		long diferencia = fechaSalida.getTime() - fechaEntrada.getTime();
		return (int) TimeUnit.DAYS.convert(diferencia, TimeUnit.MILLISECONDS);
	}

	@Override
	public String toString() {
		return "Reservacion [id=" + id + ", habitacion=" + habitacion + ", nombreCliente=" + nombreCliente
				+ ", fechaEntrada=" + fechaEntrada + ", fechaSalida=" + fechaSalida + ", cantPersonas=" + cantPersonas
				+ ", alimentos=" + alimentos + "]";
	}
}