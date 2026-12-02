import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        boolean jogarNovamente = true;

        while (jogarNovamente) {
            JogoChuunin jogo = new JogoChuunin();
            ArrayList<Jogador> jogadores = jogo.iniciarJogo();

            int vez = 0; //alterna entre 0 e 1 para saber de quem é a vez (são dois 2 jogadores)
            while (!jogo.jogoAcabou()) {
                Jogador atual = jogadores.get(vez);
                Jogador adversario = jogadores.get(1 - vez);
                jogo.jogarTurno(atual, adversario);
                vez = 1 - vez; //alterna entre 0 e 1
            }

            jogo.mostrarResultado();
            jogarNovamente = jogo.perguntarNovaPartida();
        }
        System.out.println("Fim do Jogo -_-");
    }
}