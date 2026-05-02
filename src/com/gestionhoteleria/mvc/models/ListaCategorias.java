package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

public class ListaCategorias {
	private ArrayList<Categoria> lista;
	private int contadorId;

	public ListaCategorias() {
		lista = new ArrayList<>();
		contadorId = 1;
	}

	// STORE
	public void store(Categoria item) {
		item.setId(contadorId++);
		lista.add(item);
	}

	// FIND
	public Categoria find(int id) {
		Categoria item = null;
		for (Categoria c : lista) {
			if (c.getId() == id) {
				item = c;
				break;
			}
		}
		return item;
	}

	public Categoria findByNombre(String nombre) {
		for (Categoria c : lista) {
			if (c.getNombre().equals(nombre))
				return c;
		}
		return null;
	}

	// GET DATA
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][3];

		int i = 0;

		for (Categoria item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getAlimentos();
			i++;
		}

		return data;
	}

	// GET ALL
	public ArrayList<Categoria> getAll() {
		return lista;
	}
}