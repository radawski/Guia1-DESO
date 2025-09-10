package Clases;

public class Cheque extends Pago {

    public Cheque(double importe) {
        super(importe);
    }

    @Override
    public void registrarPago(double importe){
        System.out.println("Pago con cheque registrado: $" + importe);
    }
}
