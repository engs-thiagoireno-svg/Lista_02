package Att_03;

public class Exponenciacao extends Operacao {

    @Override
    public double executar(double a, double b) {
        return Math.pow(a, b);
    }
}