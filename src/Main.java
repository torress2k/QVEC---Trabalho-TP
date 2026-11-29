public class Main {
    public static void main(String[] args) {
        Jogador[] personagens = {new Naruto(), new Sasuke(), new Gaara()};

        for (Jogador p : personagens) {
            p.contarHistoria();
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }
}