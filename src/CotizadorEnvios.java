import java.util.List;

public class CotizadorEnvios {
    public double cotizar(Transportista transportista, double pesoKg, double distanciaKm) {
        if (transportista == null) {
            throw new IllegalArgumentException("El transportista no puede ser nulo.");
        }
        return transportista.calcularCostoEnvio(pesoKg, distanciaKm);
    }

    public String generarPresupuesto(Transportista transportista, double pesoKg, double distanciaKm) {
        double total = cotizar(transportista, pesoKg, distanciaKm);
        return String.format("Transportista: %s (%s) | Peso: %.2f kg | Distancia: %.1f km | Total estimado: $%.2f",
                transportista.getNombre(), transportista.getModalidad(), pesoKg, distanciaKm, total);
    }

    public void mostrarComparativa(List<Transportista> transportistas, double pesoKg, double distanciaKm) {
        System.out.printf("%n=== Comparativa de Envío (%.2f kg - %.1f km) ===%n", pesoKg, distanciaKm);
        for (Transportista t : transportistas) {
            System.out.println(" - " + generarPresupuesto(t, pesoKg, distanciaKm));
        }
    }
}