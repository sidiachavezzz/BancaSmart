/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TicketPlataforma extends TicketAtencion {

    private boolean solicitaTarjetaAdicional;

    public TicketPlataforma(String numeroTurno, String nombreCliente, String segmento,
            double montoOperacion, boolean comprobanteImpreso,
            boolean notificacionSms, boolean monedaExtranjera,
            boolean solicitaTarjetaAdicional) {
        super(numeroTurno, nombreCliente, segmento, montoOperacion,
                comprobanteImpreso, notificacionSms, monedaExtranjera);
        setSolicitaTarjetaAdicional(solicitaTarjetaAdicional);
    }

    public boolean isSolicitaTarjetaAdicional() {
        return solicitaTarjetaAdicional;
    }

    public final void setSolicitaTarjetaAdicional(boolean solicitaTarjetaAdicional) {
        revisarSiEsModificable();
        this.solicitaTarjetaAdicional = solicitaTarjetaAdicional;
    }

    @Override
    public double calcularComision() {
        if ("VIP".equals(getSegmento())) {
            return 0.0;
        }
        double base = 100.0;
        if (solicitaTarjetaAdicional) {
            base += 150.0;
        }
        return base + calcularCargosExtra();
    }

    @Override
    public int obtenerNivelPrioridad() {
        if ("VIP".equals(getSegmento())) {
            return 1;
        }
        if ("PREFERENCIAL".equals(getSegmento())) {
            return 2;
        }
        return 3;
    }

    @Override
    public String getTipoGestion() {
        return "Plataforma de Servicios";
    }
}