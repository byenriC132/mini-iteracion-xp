public class CalculadoraEnvio {

    private static final double COSTO_ALTO = 100.0;
    private static final double COSTO_MEDIO = 50.0;
    private static final double ENVIO_GRATIS = 0.0;

    public double calcularCosto(double importe, boolean esPremium) {
        // La nueva regla de negocio va primero
        if (esPremium) {
            return ENVIO_GRATIS;
        }

        // Reglas anteriores
        if (importe < 500.0) {
            return COSTO_ALTO;
        }
        if (importe < 1000.0) {
            return COSTO_MEDIO;
        }
        return ENVIO_GRATIS;
    }
}