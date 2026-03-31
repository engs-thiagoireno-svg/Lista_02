package Att_08;

public class Main {
    public static void main(String[] args) {

        Loja loja = new Loja();

        MetodoPagamento m1 = new Credito();
        MetodoPagamento m2 = new Debito();
        MetodoPagamento m3 = new Criptomoeda();

        loja.finalizarCompra(100, m1);
        loja.finalizarCompra(100, m2);
        loja.finalizarCompra(100, m3);
    }
}