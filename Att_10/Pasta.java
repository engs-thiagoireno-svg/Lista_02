package Att_10;

import java.util.ArrayList;
import java.util.List;

public class Pasta {

    private List<Arquivo> arquivos = new ArrayList<>();

    public void adicionarArquivo(Arquivo arquivo) {
        arquivos.add(arquivo);
    }

    public void abrirTodos() {
        for (Arquivo a : arquivos) {
            a.abrir(); // polimorfismo acontece aqui
        }
    }
}