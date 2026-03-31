package Att_03;

public class Divisao extends Operacao {

    @Override
    public double executar(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Erro: divisão por zero");
            return 0;
        }
    }
}