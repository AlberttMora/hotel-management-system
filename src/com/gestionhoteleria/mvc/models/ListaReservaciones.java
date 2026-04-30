package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

public class ListaReservaciones {

	private ArrayList<Reservacion>lista;
	private int contadorId;

	public ListaReservaciones() {
		lista = new ArrayList<>();
		contadorId = 1;
	}

	//STORE
	public void store(Reservacion item) {
		item.setId(contadorId++);
		lista.add(item);
	}

	//FIND
	public Reservacion find(int id) {
		Reservacion item = null;
		for (Reservacion r : lista) {
			if(r.getId() == id) {
				item = r;
				break;
			}
		}
		return item;
	}

	//DENTROY
	public void destroy(int id) {
		Reservacion item = find(id);
		if(item != null) {
			lista.remove(item);
		}
	}

	public Object[][] getData(){

		Object[][] data = new Object[lista.size()][7];

		int i = 0;

		for (Reservacion item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getHabitacion();
			data[i][2] = item.getNombreCliente();
			data[i][3] = item.getFechaEntrada();
			data[i][4] = item.getFechaSalida();
			data[i][5] = item.getCantPersonas();
			data[i][6] = item.getAlimentos();
			i++;
		}

		return data;
	}

	//GET ALL
	public ArrayList<Reservacion> getAll() {
		return lista;
	}

	//TOP CLIENTE
	public ArrayList<String> topClientes(int n) {

		ArrayList<String> clientes = new ArrayList<>();
		ArrayList<Integer> conteo = new ArrayList<>();

		for (Reservacion r : lista) {
			String nombre = r.getNombreCliente();

			int index = clientes.indexOf(nombre);

			if (index == -1) {
				clientes.add(nombre);
				conteo.add(1);
			} else {
				conteo.set(index, conteo.get(index) + 1);
			}
		}

		ArrayList<String> resultado = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			int maximo = -1;
			int posicion = -1;

			for (int j = 0; j < conteo.size(); j++) {
				if (conteo.get(j) > maximo) {
					maximo = conteo.get(j);
					maximo = j;
				}
			}

			if (posicion != -1) {
				resultado.add(clientes.get(posicion));
				conteo.set(posicion, -1);
			}
		}

		return resultado;
	}
	//TOP ALIMENTOS
	public ArrayList<String> topAlimentos(int n) {

		ArrayList<String> alimentos = new ArrayList<>();
		ArrayList<Integer> conteo = new ArrayList<>();

		for (Reservacion r : lista) {
			for (Alimento a : r.getAlimentos().getAll()) {

				String nombre = a.getNombre();
				int index = alimentos.indexOf(nombre);

				if (index == -1) {
					alimentos.add(nombre);
					conteo.add(1);
				} else {
					conteo.set(index, conteo.get(index) + 1);
				}
			}
		}

		ArrayList<String> resultado = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			int maximo = -1;
			int posicion = -1;

			for (int j = 0; j < conteo.size(); j++) {
				if (conteo.get(j) > maximo) {
					maximo = conteo.get(j);
					posicion = j;
				}
			}

			if (posicion != -1) {
				resultado.add(alimentos.get(posicion));
				conteo.set(posicion, -1);
			}
		}

		return resultado;
	}
}