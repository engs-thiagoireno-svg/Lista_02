package Att_07;

public class Economica extends Passagem {

    public Economica(double precoBase) {
        super(precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        return precoBase * 1.10;
    }
}