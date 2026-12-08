/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TicketCreditos extends TicketAtencion {

    private int plazoMeses;

    public TicketCreditos(String numeroTurno, String nombreCliente, String segmento,
            double montoOperacion, boolean comprobanteImpreso,
            boolean notificacionSms, boolean monedaExtranjera, int plazoMeses) {
        super(numeroTurno, nombreCliente, segmento, montoOperacion,
                comprobanteImpreso, notificacionSms, monedaExtranjera);
        setPlazoMeses(plazoMeses);
    }

    public int getPlazoMeses() {
        return plazoMeses;
    }

    public final void setPlazoMeses(int plazoMeses) {
        revisarSiEsModificable();
        if (plazoMeses < 6 || plazoMeses > 60) {
            throw new IllegalArgumentException("El plazo en meses debe estar entre 6 y 60.");
        }
        this.plazoMeses = plazoMeses;
    }

    @Override
    public double calcularComision() {
        if ("VIP".equals(getSegmento())) {
            return 0.0;
        }
        double base = getMontoOperacion() * 0.015;
        return base + calcularCargosExtra();
    }

    @Override
    public int obtenerNivelPrioridad() {
        if (getMontoOperacion() >= 50000.0) {
            return 1;
        }
        return 2;
    }

    @Override
    public String getTipoGestion() {
        return "Créditos (" + plazoMeses + " meses)";
    }
}