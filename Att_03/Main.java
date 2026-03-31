package Att_03;

public class Main {
    public static void main(String[] args) {

        Operacao op1 = new Soma();
        Operacao op2 = new Divisao();
        Operacao op3 = new Exponenciacao();

        System.out.println("Soma: " + op1.executar(10, 5));
        System.out.println("Divisão: " + op2.executar(10, 2));
        System.out.println("Exponenciação: " + op3.executar(2, 3));
    }
}