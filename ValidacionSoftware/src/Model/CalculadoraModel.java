package Model;

public class CalculadoraModel {
    private final double DESCUENTO = 0.10; // 10%

    public double calcularPrecioFinal(double precioOriginal) {
        if (precioOriginal < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        return precioOriginal - (precioOriginal * DESCUENTO);
    }
}
