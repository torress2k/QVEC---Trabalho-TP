import java.util.ArrayList;
import java.util.Random;

public interface Jogo {
     ArrayList<Jogador> iniciarJogo();

    void jogarTurno(Jogador atual, Jogador adversario);

    boolean jogoAcabou();

    static int criarNumeroAleatorio() {
        return new Random().nextInt(100) + 1;
    }
}
