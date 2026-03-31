package Att_04;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Contribuinte> lista = new ArrayList<>();

        lista.add(new PessoaFisica(2000));
        lista.add(new PessoaJuridica(5000));
        lista.add(new PessoaFisica(3000));

        double totalImposto = 0;

        for (Contribuinte c : lista) {
            totalImposto += c.calcularImposto();
        }

        System.out.println("Total de imposto arrecadado: " + totalImposto);
    }
}