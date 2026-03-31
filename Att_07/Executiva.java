package Att_07;

public class Executiva extends Passagem {

    public Executiva(double precoBase) {
        super(precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        return precoBase * 1.50;
    }
}