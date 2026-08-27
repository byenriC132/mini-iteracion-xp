import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraEnvioTest {

    @Test
    public void testCostoEnvioNormal() {
        // Instanciamos la clase que aún no hemos creado (saldrá en rojo)
        CalculadoraEnvio calc = new CalculadoraEnvio();

        // Casos normales y frontera
        assertEquals(100.0, calc.calcularCosto(400.0));
        assertEquals(100.0, calc.calcularCosto(499.99));

        assertEquals(50.0, calc.calcularCosto(500.0));
        assertEquals(50.0, calc.calcularCosto(700.0));
        assertEquals(50.0, calc.calcularCosto(999.99));

        assertEquals(0.0, calc.calcularCosto(1000.0));
        assertEquals(0.0, calc.calcularCosto(1200.0));
    }
}