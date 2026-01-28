package Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import Vista.CalculadoraView;

public class CalculadoraViewTest {

    private CalculadoraView vista;

    @BeforeEach
    void setUp() {
        vista = new CalculadoraView();
    }

    @Test
    void testComponentesExisten() {
        // Validamos que los componentes no sean nulos
        assertNotNull(vista.txtPrecio, "El campo de texto de precio debe existir");
        assertNotNull(vista.btnCalcular, "El botón de calcular debe existir");
        assertNotNull(vista.lblResultado, "La etiqueta de resultado debe existir");
    }

    @Test
    void testEstadoInicial() {
        // Validamos que la vista inicie con los valores por defecto correctos
        assertEquals("", vista.txtPrecio.getText(), "El campo de texto debe iniciar vacío");
        assertEquals("Total: $0.00", vista.lblResultado.getText(), "El label debe iniciar en $0.00");
        assertTrue(vista.btnCalcular.isEnabled(), "El botón debe estar habilitado al inicio");
    }

    @Test
    void testConfiguracionVentana() {
        // Validamos propiedades básicas de la ventana
        assertEquals("Validador de Descuentos", vista.getTitle());
        assertFalse(vista.isVisible(), "La vista no debería ser visible hasta llamar a setVisible");
    }
}