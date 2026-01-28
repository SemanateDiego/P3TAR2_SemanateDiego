package Main;

import Controller.CalculadoraController;
import Model.CalculadoraModel;
import Vista.CalculadoraView;

public class Main {
    public static void main(String[] args) {
        CalculadoraView vista = new CalculadoraView();
        CalculadoraModel modelo = new CalculadoraModel();
        new CalculadoraController(vista, modelo);
        vista.setVisible(true);
    }
}
