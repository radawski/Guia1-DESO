package Clases;

public abstract class Pago {
    public double importe;

    public Pago(double importe){
        this.importe = importe;
    }

    public abstract void registrarPago(double importe);
}
