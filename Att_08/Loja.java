package Att_08;

public class Loja {

    public void finalizarCompra(double valor, MetodoPagamento metodo) {
        metodo.processar(valor);
    }
}