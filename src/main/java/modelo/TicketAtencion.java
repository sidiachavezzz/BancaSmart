/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

public abstract class TicketAtencion {

    private final String numeroTurno;
    private String nombreCliente;
    private String segmento;
    private double montoOperacion;
    private boolean comprobanteImpreso;
    private boolean notificacionSms;
    private boolean monedaExtranjera;
    private boolean atendido;

    public TicketAtencion(String numeroTurno, String nombreCliente, String segmento,
            double montoOperacion, boolean comprobanteImpreso,
            boolean notificacionSms, boolean monedaExtranjera) {

        if (numeroTurno == null || numeroTurno.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de turno es obligatorio.");
        }
        this.numeroTurno = numeroTurno.trim();
        this.atendido = false;

        setNombreCliente(nombreCliente);
        setSegmento(segmento);
        setMontoOperacion(montoOperacion);
        setComprobanteImpreso(comprobanteImpreso);
        setNotificacionSms(notificacionSms);
        setMonedaExtranjera(monedaExtranjera);
    }

    // Si el ticket ya fue atendido, no deja modificar sus datos
    protected void revisarSiEsModificable() {
        if (this.atendido) {
            throw new IllegalStateException("El ticket " + numeroTurno + " ya fue atendido y no se puede modificar.");
        }
    }

    public abstract double calcularComision();

    public abstract int obtenerNivelPrioridad();

    public abstract String getTipoGestion();

    protected double calcularCargosExtra() {
        double extra = 0.0;
        if (notificacionSms) {
            extra += 10.0;
        }
        if (monedaExtranjera) {
            extra += 35.0;
        }
        return extra;
    }

    public String getNumeroTurno() {
        return numeroTurno;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public final void setNombreCliente(String nombreCliente) {
        revisarSiEsModificable();
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar el nombre del cliente.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public String getSegmento() {
        return segmento;
    }

    public final void setSegmento(String segmento) {
        revisarSiEsModificable();
        if (segmento == null) {
            throw new IllegalArgumentException("El segmento es obligatorio.");
        }
        String seg = segmento.trim().toUpperCase();
        if (!seg.equals("REGULAR") && !seg.equals("PREFERENCIAL") && !seg.equals("VIP")) {
            throw new IllegalArgumentException("Segmento no válido (use REGULAR, PREFERENCIAL o VIP).");
        }
        this.segmento = seg;
    }

    public double getMontoOperacion() {
        return montoOperacion;
    }

    public final void setMontoOperacion(double montoOperacion) {
        revisarSiEsModificable();
        if (montoOperacion <= 0.0) {
            throw new IllegalArgumentException("El monto debe ser mayor a L 0.00.");
        }
        this.montoOperacion = montoOperacion;
    }

    public boolean isComprobanteImpreso() {
        return comprobanteImpreso;
    }

    public final void setComprobanteImpreso(boolean comprobanteImpreso) {
        revisarSiEsModificable();
        this.comprobanteImpreso = comprobanteImpreso;
    }

    public boolean isNotificacionSms() {
        return notificacionSms;
    }

    public final void setNotificacionSms(boolean notificacionSms) {
        revisarSiEsModificable();
        this.notificacionSms = notificacionSms;
    }

    public boolean isMonedaExtranjera() {
        return monedaExtranjera;
    }

    public final void setMonedaExtranjera(boolean monedaExtranjera) {
        revisarSiEsModificable();
        this.monedaExtranjera = monedaExtranjera;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void setAtendido(boolean atendido) {
        if (this.atendido && !atendido) {
            throw new IllegalStateException("Un ticket ya atendido no puede volver a pendiente.");
        }
        this.atendido = atendido;
    }
}