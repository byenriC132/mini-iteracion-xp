import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraEnvioTest {

    @Test
    public void testCostoEnvioNormal() {
        CalculadoraEnvio calc = new CalculadoraEnvio();

        // Se le añade 'false' porque NO son premium
        assertEquals(100.0, calc.calcularCosto(400.0, false));
        assertEquals(50.0, calc.calcularCosto(500.0, false));
        assertEquals(0.0, calc.calcularCosto(1000.0, false));
    }

    @Test
    public void testClientePremiumSiempreGratis() {
        CalculadoraEnvio calc = new CalculadoraEnvio();

        // Se le añade 'true' porque SÍ son premium. No importa el monto, debe ser 0.0
        assertEquals(0.0, calc.calcularCosto(100.0, true));
        assertEquals(0.0, calc.calcularCosto(600.0, true));
    }
}