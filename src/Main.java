import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CotizadorEnvios cotizador = new CotizadorEnvios();

        List<Transportista> opciones = new ArrayList<>();
        opciones.add(new CorreoTradicional("Correo Nacional", 1500.0, 320.0, 12.0));
        opciones.add(new EnvioExpressAereo("SkyCargo Express", 4500.0, 850.0, 28.0));
        opciones.add(new TransporteMaritimo("OceanFreight Global", 3200.0, 210.0, 9.5));

        double pesoPaquete = 14.5;
        double distanciaEnvio = 1850.0;

        cotizador.mostrarComparativa(opciones, pesoPaquete, distanciaEnvio);

        System.out.println("\n--- Cotización individual ---");
        System.out.println(cotizador.generarPresupuesto(opciones.get(1), 6.0, 900.0));
    }
}