package decorator;

import core.Reporte;

public class SeccionEnvios extends ReporteDecorator {

    public SeccionEnvios(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("\n--- DETALLE DE ENVÍOS ---");
        System.out.println("Lima      -> 2 pedidos");
        System.out.println("Arequipa  -> 1 pedido");
        System.out.println("Cusco     -> 1 pedido");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Envíos";
    }
}