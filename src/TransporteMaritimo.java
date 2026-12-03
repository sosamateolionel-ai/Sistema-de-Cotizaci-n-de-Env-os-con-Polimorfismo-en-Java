public class TransporteMaritimo extends Transportista {
    private static final double FACTOR_KM_LARGA_DISTANCIA = 0.45;
    private static final double TASA_MANIPULACION_PORTUARIA = 1800.0;

    public TransporteMaritimo(String nombre, double tarifaBase, double costoPorKg, double costoPorKm) {
        super(nombre, tarifaBase, costoPorKg, costoPorKm);
    }

    @Override
    public double calcularCostoEnvio(double pesoKg, double distanciaKm) {
        validarParametrosEnvio(pesoKg, distanciaKm);
        double factorKm = distanciaKm > 1000 ? FACTOR_KM_LARGA_DISTANCIA : 0.70;
        double recargoPeso = pesoKg > 20 ? (pesoKg - 20) * 120.0 : 0.0;
        return tarifaBase + TASA_MANIPULACION_PORTUARIA + (pesoKg * costoPorKg * 0.9) + recargoPeso
                + (distanciaKm * costoPorKm * factorKm);
    }

    @Override
    public String getModalidad() {
        return "Transporte Marítimo de Cargas";
    }
}