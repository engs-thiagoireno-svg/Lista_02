package Att_07;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Passagem> lista = new ArrayList<>();

        lista.add(new Economica(1000));
        lista.add(new Executiva(1000));
        lista.add(new PrimeiraClasse(1000));

        for (Passagem p : lista) {
            System.out.println("Preço final: R$ " + p.calcularPrecoFinal());
        }
    }
}