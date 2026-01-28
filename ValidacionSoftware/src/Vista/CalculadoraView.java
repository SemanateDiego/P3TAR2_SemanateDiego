package Vista;

import javax.swing.*;
import java.awt.*;

public class CalculadoraView extends JFrame {
    public JTextField txtPrecio = new JTextField(10);
    public JButton btnCalcular = new JButton("Calcular Descuento");
    public JLabel lblResultado = new JLabel("Total: $0.00");
    //Simulacion de error
    //public JLabel lblResultado = new JLabel("Error de Carga");
    

    public CalculadoraView() {
        this.setTitle("Validador de Descuentos");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);
        this.setLayout(new FlowLayout());

        this.add(new JLabel("Precio:"));
        this.add(txtPrecio);
        this.add(btnCalcular);
        this.add(lblResultado);
    }
}
