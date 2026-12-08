/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TicketCaja extends TicketAtencion {

    private String tipoMovimiento;

    public TicketCaja(String numeroTurno, String nombreCliente, String segmento,
            double montoOperacion, boolean comprobanteImpreso,
            boolean notificacionSms, boolean monedaExtranjera, String tipoMovimiento) {
        super(numeroTurno, nombreCliente, segmento, montoOperacion,
                comprobanteImpreso, notificacionSms, monedaExtranjera);
        setTipoMovimiento(tipoMovimiento);
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public final void setTipoMovimiento(String tipoMovimiento) {
        revisarSiEsModificable();
        if (tipoMovimiento == null) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de movimiento.");
        }
        String mov = tipoMovimiento.trim();
        if (!mov.equalsIgnoreCase("Depósito") && !mov.equalsIgnoreCase("Deposito")
                && !mov.equalsIgnoreCase("Retiro")) {
            throw new IllegalArgumentException("Movimiento no válido. Use Depósito o Retiro.");
        }
        this.tipoMovimiento = mov.equalsIgnoreCase("Retiro") ? "Retiro" : "Depósito";
    }

    @Override
    public double calcularComision() {
        if ("VIP".equals(getSegmento())) {
            return 0.0;
        }
        double base = 0.0;
        if ("Retiro".equals(tipoMovimiento) && getMontoOperacion() > 10000.0) {
            base = 25.0;
        }
        return base + calcularCargosExtra();
    }

    @Override
    public int obtenerNivelPrioridad() {
        if ("PREFERENCIAL".equals(getSegmento()) || "VIP".equals(getSegmento())) {
            return 1;
        }
        return 2;
    }

    @Override
    public String getTipoGestion() {
        return "Caja (" + tipoMovimiento + ")";
    }
}