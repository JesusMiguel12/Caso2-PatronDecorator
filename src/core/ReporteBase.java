package core;

public class ReporteBase implements Reporte {

    @Override
    public void generar() {

        System.out.println("===== REPORTE DE VENTAS =====");

        System.out.println("Venta 1 -> Laptop  : S/ 2500");
        System.out.println("Venta 2 -> Mouse   : S/ 80");
        System.out.println("Venta 3 -> Teclado : S/ 150");
    }

    @Override
    public String getDescripcion() {
        return "Reporte base";
    }
}