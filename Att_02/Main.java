package Att_02;

public class Main {
    public static void main(String[] args) {

        RedeSocial insta = new Instagram("thiago");
        RedeSocial twitter = new Twitter("thiago");

        insta.postar("Curtindo o dia ☀️");
        twitter.postar("Esse é um tweet curto!");

        // Teste de mensagem longa
        twitter.postar("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat...");
    }
}