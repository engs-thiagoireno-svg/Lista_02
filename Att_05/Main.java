package Att_05;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Item> lista = new ArrayList<>();

        lista.add(new Item("Arroz", 20.50));
        lista.add(new Item("Feijão", 8.30));
        lista.add(new Item("Leite", 4.90));

        // foreach imprimindo diretamente o objeto
        for (Item item : lista) {
            System.out.println(item);
        }
    }
}