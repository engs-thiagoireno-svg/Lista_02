package Att_10;

public class Main {
    public static void main(String[] args) {

        Pasta pasta = new Pasta();

        pasta.adicionarArquivo(new Imagem("foto.png", 2.5));
        pasta.adicionarArquivo(new Texto("doc.txt", 1.0));
        pasta.adicionarArquivo(new Video("video.mp4", 50.0));

        pasta.abrirTodos();
    }
}