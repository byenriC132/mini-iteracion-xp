public class CalculadoraEnvio {

    public double calcularCosto(double importe) {
        if (importe < 500) {
            return 100.0;
        }
        if (importe < 1000) {
            return 50.0;
        }
        return 0.0;
    }
}