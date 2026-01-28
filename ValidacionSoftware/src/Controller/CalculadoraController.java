package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import Model.CalculadoraModel;
import Vista.CalculadoraView;

public class CalculadoraController {
    private CalculadoraView vista;
    private CalculadoraModel modelo;

    public CalculadoraController(CalculadoraView vista, CalculadoraModel modelo) {
        this.vista = vista;
        this.modelo = modelo;

        this.vista.btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double precio = Double.parseDouble(vista.txtPrecio.getText());
                    double resultado = modelo.calcularPrecioFinal(precio);
                    vista.lblResultado.setText("Total: $" + resultado);
                 // Código con FALLO (Simulación):
                    //vista.lblResultado.setText("Total: $0.00"); // Forzamos un valor estático incorrecto
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(vista, "Error: Ingrese un número válido");
                }
            }
        });
    }
}