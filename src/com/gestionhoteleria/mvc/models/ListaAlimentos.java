package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

public class ListaAlimentos {
	private ArrayList<Alimento> lista;
	private int contadorId;

	public ListaAlimentos() {
		lista = new ArrayList<>();
		contadorId = 1;
	}

	// STORE
	public void store(Alimento item) {
		item.setId(contadorId++);
		lista.add(item);
	}

	// FIND
	public Alimento find(int id) {
		Alimento item = null;
		for (Alimento a : lista) {
			if (a.getId() == id) {
				item = a;
				break;
			}
		}
		return item;
	}

	// Busca un alimento por nombre
	public Alimento findByNombre(String nombre) {
		for (Alimento a : lista) {
			if (a.getNombre().equals(nombre)) {
				return a;
			}
		}
		return null;
	}

	// [AM] - agregado: Para poder eliminar alimentos
	// Elimina un alimento por ID
	public void destroy(int id) {
		Alimento item = find(id);
		if (item != null) {
			lista.remove(item);
		}
	}

	// GET DATA
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][3];

		int i = 0;

		for (Alimento item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getPrecio();
			i++;
		}

		return data;
	}

	// [AM] - agregado: columnas para la JTable
	public String[] getColumns() {
		return new String[] { "ID", "Alimento", "Precio" };
	}

	// GET ALL
	public ArrayList<Alimento> getAll() {
		return lista;
	}
}