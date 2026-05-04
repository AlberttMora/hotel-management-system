package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

public class ListaHabitaciones {
	private ArrayList<Habitacion> lista;
	private int contadorId;

	public ListaHabitaciones() {
		lista = new ArrayList<>();
		contadorId = 1;
	}

	// STORE
	public void store(Habitacion item) {
		item.setId(contadorId++);
		lista.add(item);
	}

	// FIND
	public Habitacion find(int id) {
		Habitacion item = null;
		for (Habitacion h : lista) {
			if (h.getId() == id) {
				item = h;
				break;
			}
		}
		return item;
	}

	// Busca una habitacion por nombre
	public Habitacion findByNombre(String nombre) {
		for (Habitacion h : lista) {
			if (h.getNombre().equals(nombre)) {
				return h;
			}
		}
		return null;
	}

	// GET DATA
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][4];

		int i = 0;

		for (Habitacion item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getCapacidad();
			data[i][3] = item.getTarifa();
			i++;
		}

		return data;
	}

	// GET ALL
	public ArrayList<Habitacion> getAll() {
		return lista;
	}
}