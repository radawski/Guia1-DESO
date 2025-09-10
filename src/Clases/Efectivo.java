package Clases;

public class Efectivo extends Pago {
    public Efectivo(double importe) {
        super(importe);
    }

    @Override
    public void registrarPago(double importe) {
        System.out.println("Efectivo procesado: $" + importe);
    }
}