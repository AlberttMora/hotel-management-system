package com.gestionhoteleria.mvc.models;

import java.util.Date;
import java.util.ArrayList;

public class ListaReservaciones {

    private ArrayList<Reservacion> lista;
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
        // [AM] - simplificado: eliminada variable intermedia, retorna directo
        for (Reservacion r : lista) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    //DESTROY
    public void destroy(int id) {
        Reservacion item = find(id);
        if (item != null) {
            lista.remove(item);
        }
    }

    public Object[][] getData() {
        Object[][] data = new Object[lista.size()][7];
        int i = 0;
        for (Reservacion item : lista) {
            data[i][0] = item.getId();
            data[i][1] = item.getNombreCliente();
            data[i][2] = item.getHabitacion().getNombre(); // [AM] - corregido: mostraba objeto, ahora muestra nombre
            data[i][3] = item.getFechaEntrada();
            data[i][4] = item.getFechaSalida();
            data[i][5] = item.getCantPersonas();
            data[i][6] = item.getCantNoches();             // [AM] - corregido: mostraba objeto alimentos, ahora muestra noches
            i++;
        }
        return data;
    }

    // [AM] - agregado: columnas para la JTable
    public String[] getColumns() {
        return new String[]{"ID", "Cliente", "Habitación", "Entrada", "Salida", "Personas", "Noches"};
    }
    
    // Retorna las columnas para el reporte de clientes frecuentes
    public String[] getColumnsClientes() {
        return new String[]{"Cliente", "Reservaciones"};
    }

    // Retorna las columnas para el reporte de alimentos mas consumidos
    public String[] getColumnsAlimentos() {
        return new String[]{"ID", "Alimento", "Cantidad"};
    }

    // [AM] - agregado: retorna cantidad de reservaciones
    public int getSize() {
        return lista.size();
    }

    //GET ALL
    public ArrayList<Reservacion> getAll() {
        return lista;
    }

    // [AM] - agregado: metodo auxiliar para obtener el indice del valor maximo
    private int getIndiceMayor(ArrayList<Integer> conteo) {
        int maximo = -1;
        int posicion = -1;
        for (int j = 0; j < conteo.size(); j++) {
            if (conteo.get(j) > maximo) {
                maximo = conteo.get(j);
                posicion = j;
            }
        }
        return posicion;
    }

  //TOP CLIENTES
    public Object[][] topClientes(int n) {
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

        Object[][] resultado = new Object[Math.min(n, clientes.size())][2]; // [AM] Math.min para no crear mal el tamano
        for (int i = 0; i < resultado.length; i++) {
            int posicion = getIndiceMayor(conteo);
            resultado[i][0] = clientes.get(posicion);
            resultado[i][1] = conteo.get(posicion);
            conteo.set(posicion, -1);
        }
        return resultado;
    }

  //TOP ALIMENTOS
    public Object[][] topAlimentos(int n) {
        ArrayList<String> alimentos = new ArrayList<>();
        ArrayList<Integer> ids = new ArrayList<>();
        ArrayList<Integer> conteo = new ArrayList<>();

        for (Reservacion r : lista) {
            for (Alimento a : r.getAlimentos().getAll()) {
                int index = alimentos.indexOf(a.getNombre());
                if (index == -1) {
                    alimentos.add(a.getNombre());
                    ids.add(a.getId());
                    conteo.add(1);
                } else {
                    conteo.set(index, conteo.get(index) + 1);
                }
            }
        }

        Object[][] resultado = new Object[Math.min(n, alimentos.size())][3]; 
        for (int i = 0; i < resultado.length; i++) {
            int posicion = getIndiceMayor(conteo);
            resultado[i][0] = ids.get(posicion);
            resultado[i][1] = alimentos.get(posicion);
            resultado[i][2] = conteo.get(posicion);
            conteo.set(posicion, -1);
        }
        return resultado;
    }
    
  //VENTAS POR RANGO
    public Object[] ventasPorRango(Date inicio, Date fin) {
        int totalReservaciones = 0;
        double totalHospedaje = 0;
        double totalAlimentos = 0;

        for (Reservacion r : lista) {
            if (!r.getFechaEntrada().before(inicio) && !r.getFechaEntrada().after(fin)) {
                totalReservaciones++;
                totalHospedaje += r.getCantPersonas() * r.getHabitacion().getTarifa() * r.getCantNoches();
                totalAlimentos += calcularTotalAlimentos(r);
            }
        }

        return new Object[]{totalReservaciones, totalHospedaje, totalAlimentos};
    }

    // [AM] - agregado: auxiliar para calcular el total de alimentos de una reservacion
    private double calcularTotalAlimentos(Reservacion r) {
        double total = 0;
        for (Alimento a : r.getAlimentos().getAll()) {
            total += a.getPrecio();
        }
        return total;
    }
    
    // [AM] - agregado: verifica si una habitacion esta disponible en el rango de fechas dado
    public boolean estaDisponible(Habitacion habitacion, Date fechaEntrada, Date fechaSalida) {
        for (Reservacion r : lista) {
            if (r.getHabitacion().getId() == habitacion.getId()) {
                if (!fechaEntrada.after(r.getFechaSalida()) && !fechaSalida.before(r.getFechaEntrada())) {
                    return false;
                }
            }
        }
        return true;
    }
}