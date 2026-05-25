import core.Reporte;
import core.ReporteBase;
import decorator.SeccionEnvios;
import decorator.SeccionGrafico;
import decorator.SeccionTotales;

public class Main {

    public static void main(String[] args) {

        System.out.println("========== REPORTE 1 ==========");
        Reporte reporte1 = new ReporteBase();
        reporte1.generar();

        System.out.println("\n========== REPORTE 2 ==========");
        Reporte reporte2 = new SeccionTotales(new ReporteBase());
        reporte2.generar();

        System.out.println("\n========== REPORTE 3 ==========");
        Reporte reporte3 = new SeccionTotales(new SeccionGrafico(new ReporteBase()));
        reporte3.generar();

        System.out.println("\n========== REPORTE 4 ==========");
        Reporte reporte4 = new SeccionEnvios(new SeccionTotales(new SeccionGrafico(new ReporteBase())));
        reporte4.generar();
    }
}
