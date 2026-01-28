package Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import Model.CalculadoraModel;

public class CalculadoraModelTest {
    CalculadoraModel modelo = new CalculadoraModel();

    @Test
    void testCalculoCorrecto() {
        // Caso de éxito: 100 -> 90
        assertEquals(90.0, modelo.calcularPrecioFinal(100.0), "El descuento debe ser del 10%");
    }

    @Test
    void testExcepcionNegativos() {
        // Caso de error: Debe lanzar excepción si el precio es -5
        assertThrows(IllegalArgumentException.class, () -> modelo.calcularPrecioFinal(-5.0));
    }
}
