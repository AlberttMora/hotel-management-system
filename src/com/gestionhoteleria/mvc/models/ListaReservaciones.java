package com.gestionhoteleria.mvc.models;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/**
 * Clase que gestiona la lista de reservaciones del sistema.
 * Permite realizar operaciones CRUD, generar reportes y validar disponibilidad.
 */
public class ListaReservaciones {
    /** Lista interna que almacena las reservaciones. */
    private ArrayList<Reservacion> lista;
    /** Contador para asignar IDs únicos a cada reservación. */
    private int contadorId;
    /**
     * Constructor de la clase.
     * Inicializa la lista de reservaciones y el contador de IDs.
     */
    public ListaReservaciones() {
        lista = new ArrayList<>();
        contadorId = 1;
    }
    /**
     * Agrega una nueva reservación a la lista.
     *
     * @param item reservación a agregar
     */
    public void store(Reservacion item) {
        item.setId(contadorId++);
        lista.add(item);
    }
    /**
     * Busca una reservación por su ID.
     *
     * @param id identificador de la reservación
     * @return reservación encontrada o null si no existe
     */
    public Reservacion find(int id) {
        for (Reservacion r : lista) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }
    /**
     * Elimina una reservación por su ID.
     *
     * @param id identificador de la reservación
     */
    public void destroy(int id) {
        Reservacion item = find(id);
        if (item != null) {
            lista.remove(item);
        }
    }
    /**
     * Obtiene los datos de las reservaciones en formato de matriz,
     * útil para cargar en una JTable.
     *
     * @return matriz de datos de reservaciones
     */
    public Object[][] getData() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Object[][] data = new Object[lista.size()][7];

        int i = 0;
        for (Reservacion item : lista) {
            data[i][0] = item.getId();
            data[i][1] = item.getNombreCliente();
            data[i][2] = item.getHabitacion().getNombre();
            data[i][3] = sdf.format(item.getFechaEntrada());
            data[i][4] = sdf.format(item.getFechaSalida());
            data[i][5] = item.getCantPersonas();
            data[i][6] = item.getCantNoches();
            i++;
        }
        return data;
    }
    /**
     * Obtiene los nombres de columnas para la tabla de reservaciones.
     *
     * @return arreglo de nombres de columnas
     */
    public String[] getColumns() {
        return new String[]{"ID", "Cliente", "Habitación", "Entrada", "Salida", "Personas", "Noches"};
    }
    /**
     * Columnas para la tabla de top clientes.
     *
     * @return nombres de columnas
     */
    public String[] getColumnsClientes() {
        return new String[]{"Cliente", "Reservaciones"};
    }
    /**
     * Columnas para la tabla de top alimentos.
     *
     * @return nombres de columnas
     */
    public String[] getColumnsAlimentos() {
        return new String[]{"#", "Alimento", "Cantidad"};
    }
    /**
     * Obtiene la cantidad total de reservaciones.
     *
     * @return tamaño de la lista
     */
    public int getSize() {
        return lista.size();
    }
    /**
     * Obtiene la lista completa de reservaciones.
     *
     * @return lista de reservaciones
     */
    public ArrayList<Reservacion> getAll() {
        return lista;
    }
    /**
     * Método auxiliar que obtiene la posición del valor máximo en una lista.
     *
     * @param conteo lista de valores
     * @return índice del mayor valor
     */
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
    /**
     * Obtiene los clientes con mayor cantidad de reservaciones.
     *
     * @param n cantidad de resultados a mostrar
     * @return matriz con los top clientes
     */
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

        Object[][] resultado = new Object[Math.min(n, clientes.size())][2];

        for (int i = 0; i < resultado.length; i++) {
            int posicion = getIndiceMayor(conteo);
            resultado[i][0] = clientes.get(posicion);
            resultado[i][1] = conteo.get(posicion);
            conteo.set(posicion, -1);
        }

        return resultado;
    }
    /**
     * Obtiene los alimentos más consumidos en todas las reservaciones.
     *
     * @param n cantidad de resultados a mostrar
     * @return matriz con los top alimentos
     */
    public Object[][] topAlimentos(int n) {
        ArrayList<String> alimentos = new ArrayList<>();
        ArrayList<Integer> conteo = new ArrayList<>();

        for (Reservacion r : lista) {
            for (Alimento a : r.getAlimentos().getAll()) {
                int index = alimentos.indexOf(a.getNombre());

                if (index == -1) {
                    alimentos.add(a.getNombre());
                    conteo.add(1);
                } else {
                    conteo.set(index, conteo.get(index) + 1);
                }
            }
        }

        Object[][] resultado = new Object[Math.min(n, alimentos.size())][3];

        for (int i = 0; i < resultado.length; i++) {
            int posicion = getIndiceMayor(conteo);
            resultado[i][0] = i + 1;
            resultado[i][1] = alimentos.get(posicion);
            resultado[i][2] = conteo.get(posicion);
            conteo.set(posicion, -1);
        }

        return resultado;
    }
    /**
     * Calcula las ventas dentro de un rango de fechas.
     *
     * @param inicio fecha inicial
     * @param fin fecha final
     * @return arreglo con total reservaciones, hospedaje y alimentos
     */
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
    /**
     * Método auxiliar que calcula el total de alimentos de una reservación.
     *
     * @param r reservación
     * @return total de alimentos
     */
    private double calcularTotalAlimentos(Reservacion r) {
        double total = 0;

        for (Alimento a : r.getAlimentos().getAll()) {
            total += a.getPrecio();
        }

        return total;
    }
    /**
     * Verifica si una habitación está disponible en un rango de fechas.
     *
     * @param habitacion habitación a validar
     * @param fechaEntrada fecha de entrada
     * @param fechaSalida fecha de salida
     * @return true si está disponible, false si hay conflicto
     */
    public boolean estaDisponible(Habitacion habitacion, Date fechaEntrada, Date fechaSalida) {
        for (Reservacion r : lista) {
            if (r.getHabitacion().getId() == habitacion.getId()) {

                // Validación de cruce de fechas
                if (!fechaEntrada.after(r.getFechaSalida()) && !fechaSalida.before(r.getFechaEntrada())) {
                    return false;
                }
            }
        }
        return true;
    }
}