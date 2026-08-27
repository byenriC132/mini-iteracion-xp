import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraEnvioTest {

    @Test
    void pedidoDe400DebeCobrar100DeEnvio() {
        CalculadoraEnvio calculadora = new CalculadoraEnvio();

        assertEquals(100, calculadora.calcularEnvio(400));
    }
}