public abstract class Transportista {
    private final String nombre;
    protected final double tarifaBase;
    protected final double costoPorKg;
    protected final double costoPorKm;

    protected Transportista(String nombre, double tarifaBase, double costoPorKg, double costoPorKm) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del transportista no puede estar vacío.");
        }
        if (tarifaBase < 0 || costoPorKg < 0 || costoPorKm < 0) {
            throw new IllegalArgumentException("Las tarifas y costos no pueden ser negativos.");
        }
        this.nombre = nombre;
        this.tarifaBase = tarifaBase;
        this.costoPorKg = costoPorKg;
        this.costoPorKm = costoPorKm;
    }

    public String getNombre() {
        return nombre;
    }

    protected void validarParametrosEnvio(double pesoKg, double distanciaKm) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("El peso del paquete debe ser mayor a 0 kg.");
        }
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor a 0 km.");
        }
    }

    public abstract double calcularCostoEnvio(double pesoKg, double distanciaKm);

    public abstract String getModalidad();
}