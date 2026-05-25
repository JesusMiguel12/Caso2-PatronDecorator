package decorator;

import core.Reporte;

public class SeccionTotales extends ReporteDecorator {

    public SeccionTotales(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("\n--- SECCIÓN TOTALES ---");
        System.out.println("TOTAL GENERAL: S/ 2730");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Totales";
    }
}