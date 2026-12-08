/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author newfr
 */

import java.util.ArrayList;
import java.util.List;
import modelo.TicketAtencion;

public class GestorSucursal {

    private final List<TicketAtencion> colaEspera;
    private final List<TicketAtencion> historialAtendidos;
    private int contCaja = 1;
    private int contPlataforma = 1;
    private int contCreditos = 1;

    public GestorSucursal() {
        this.colaEspera = new ArrayList<>();
        this.historialAtendidos = new ArrayList<>();
    }

    public String generarSiguienteCodigo(String prefijo) {
        switch (prefijo) {
            case "C":
                return String.format("C-%02d", contCaja);
            case "P":
                return String.format("P-%02d", contPlataforma);
            case "R":
                return String.format("R-%02d", contCreditos);
            default:
                throw new IllegalArgumentException("Prefijo inválido: " + prefijo);
        }
    }

    public void agregarTicket(TicketAtencion ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("El ticket no puede ser nulo.");
        }
        colaEspera.add(ticket);

        String codigo = ticket.getNumeroTurno();
        if (codigo.startsWith("C-")) {
            contCaja++;
        } else if (codigo.startsWith("P-")) {
            contPlataforma++;
        } else if (codigo.startsWith("R-")) {
            contCreditos++;
        }
    }

    public List<TicketAtencion> getColaEspera() {
        return new ArrayList<>(colaEspera);
    }

    public List<TicketAtencion> getHistorialAtendidos() {
        return new ArrayList<>(historialAtendidos);
    }
    public TicketAtencion atenderSiguiente() {
        if (colaEspera.isEmpty()) {
            return null;
        }

        TicketAtencion elegido = colaEspera.get(0);
        for (int i = 1; i < colaEspera.size(); i++) {
            TicketAtencion candidato = colaEspera.get(i);
            if (candidato.obtenerNivelPrioridad() < elegido.obtenerNivelPrioridad()) {
                elegido = candidato;
            }
        }

        colaEspera.remove(elegido);
        elegido.setAtendido(true);
        historialAtendidos.add(elegido);
        return elegido;
    }

    public int getCantidadPendientes() {
        return colaEspera.size();
    }

    public int getCantidadAtendidos() {
        return historialAtendidos.size();
    }

    public double getTotalComisionesRecaudadas() {
        double total = 0.0;
        for (TicketAtencion t : historialAtendidos) {
            total += t.calcularComision();
        }
        return total;
    }
}

