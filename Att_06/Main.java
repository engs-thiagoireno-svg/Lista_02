package Att_06;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Conteudo> lista = new ArrayList<>();

        lista.add(new Filme("Vingadores"));
        lista.add(new Serie("Stranger Things", 10));
        lista.add(new Documentario("Planeta Terra"));

        double total = 0;

        for (Conteudo c : lista) {
            System.out.println(c.titulo + " - R$ " + c.getPreco());
            total += c.getPreco();
        }

        System.out.println("Total: R$ " + total);
    }
}