package Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Controller.CalculadoraController;
import Model.CalculadoraModel;
import Vista.CalculadoraView;

public class CalculadoraControllerTest {

    private CalculadoraView vista;
    private CalculadoraModel modelo;
    private CalculadoraController controlador;

    @BeforeEach
    void setUp() {
        // Inicializamos los componentes
        vista = new CalculadoraView();
        modelo = new CalculadoraModel();
        controlador = new CalculadoraController(vista, modelo);
    }

    @Test
    void testFlujoCalculoExitoso() {
        // 1. Simulamos la entrada del usuario en la vista
        vista.txtPrecio.setText("200.0");

        // 2. Simulamos el clic en el botón (dispara el ActionListener)
        vista.btnCalcular.doClick();

        // 3. Verificamos que la vista se haya actualizado con el valor correcto
        // 200 - 10% = 180.0
        assertEquals("Total: $180.0", vista.lblResultado.getText(), 
            "El controlador no actualizó la vista con el resultado esperado");
    }

    @Test
    void testManejoErrorFormato() {
        // 1. Ingresamos un texto no numérico
        vista.txtPrecio.setText("abc");

        // 2. Ejecutamos la acción (esto debería disparar el catch en tu controlador)
        // Nota: El JOptionPane se abrirá, en tests automatizados avanzados se mockea, 
        // pero para tu tarea, verificar que la etiqueta NO cambie es suficiente.
        vista.btnCalcular.doClick();

        assertEquals("Total: $0.00", vista.lblResultado.getText(), 
            "La etiqueta cambió a pesar de haber un error de formato");
    }
}