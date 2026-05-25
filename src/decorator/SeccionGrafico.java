package decorator;

import core.Reporte;

public class SeccionGrafico extends ReporteDecorator {

    public SeccionGrafico(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("\n--- GRÁFICO DE BARRAS ---");
        System.out.println("Laptop  : ██████████");
        System.out.println("Mouse   : ██");
        System.out.println("Teclado : ███");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Gráfico";
    }
}