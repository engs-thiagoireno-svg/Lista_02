package Att_01;

public class Main {
    public static void main(String[] args) {

        Instrumento i1 = new Violao();
        Instrumento i2 = new Bateria();

        i1.tocar();
        i2.tocar();
    }
}