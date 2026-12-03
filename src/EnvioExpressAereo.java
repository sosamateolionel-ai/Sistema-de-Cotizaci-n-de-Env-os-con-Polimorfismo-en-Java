public class EnvioExpressAereo extends Transportista {
    private static final double MULTIPLICADOR_AEREO = 1.65;
    private static final double RECARGO_SEGURIDAD = 2500.0;

    public EnvioExpressAereo(String nombre, double tarifaBase, double costoPorKg, double costoPorKm) {
        super(nombre, tarifaBase, costoPorKg, costoPorKm);
    }

    @Override
    public double calcularCostoEnvio(double pesoKg, double distanciaKm) {
        validarParametrosEnvio(pesoKg, distanciaKm);
        double subtotal = tarifaBase + (pesoKg * costoPorKg * 1.4) + (distanciaKm * costoPorKm * 1.25);
        return (subtotal * MULTIPLICADOR_AEREO) + RECARGO_SEGURIDAD;
    }

    @Override
    public String getModalidad() {
        return "Mensajería Express Aérea";
    }
}