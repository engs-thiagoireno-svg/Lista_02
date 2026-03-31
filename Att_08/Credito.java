package Att_08;

public class Credito extends MetodoPagamento {

    @Override
    public void processar(double valor) {
        double total = valor * 1.05;
        System.out.println("Cobrando R$ " + total + " no cartão... Taxa de 5%");
    }
}