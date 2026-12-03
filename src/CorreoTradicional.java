public class CorreoTradicional extends Transportista {
    private static final double FACTOR_DISTANCIA = 0.85;

    public CorreoTradicional(String nombre, double tarifaBase, double costoPorKg, double costoPorKm) {
        super(nombre, tarifaBase, costoPorKg, costoPorKm);
    }

    @Override
    public double calcularCostoEnvio(double pesoKg, double distanciaKm) {
        validarParametrosEnvio(pesoKg, distanciaKm);
        return tarifaBase + (pesoKg * costoPorKg) + (distanciaKm * costoPorKm * FACTOR_DISTANCIA);
    }

    @Override
    public String getModalidad() {
        return "Correo Postal Tradicional";
    }
}