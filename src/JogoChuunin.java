import java.util.ArrayList;

public class JogoChuunin implements Jogo {
    private ArrayList<Jogador> jogadores = new ArrayList<>();

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        //reseta tudo pra poder iniciar novo jogo
        Jogador.resetarEscolhas();
        jogadores.clear();

        //Contexto
        System.out.println("\nDurante o Exame Chuunin do Naruto Clássico, Orochimaru invadiu Konoha, interrompendo as lutas finais do torneio.");
        System.out.println("Com isso, nunca descobrimos quem seria o grande vencedor daquela edição...");
        System.out.println("Entre os principais candidatos ao título estavam Naruto, Sasuke e Gaara.\n");
        pausarTextos();

        //Regras
        System.out.println("=======================================");
        System.out.println("BEM VINDO AO QUEM VENCERIA O EXAME CHUNNIN!");
        System.out.println("=======================================");
        pausarTextos();

        System.out.println("Onde dois ninjas se enfrentam em um duelo por turnos.");
        System.out.println("A cada turno, o jogador escolhe uma ação:");
        System.out.println("  1 - Taijutsu: causa dano sem gastar chakra");
        System.out.println("  2 - Jutsu: gasta chakra para causar mais dano com um ataque especial");
        System.out.println("  3 - Defender: reduz o dano do próximo ataque sofrido");
        System.out.println("  4 - Recuperar chakra: recupera o chakra gasto durante a batalha (apenas uma vez por batalha)");
        System.out.println("Vence quem deixar o adversário sem pontos de vida.");
        pausarTextos();

        System.out.println("\n=======================================");
        System.out.println("            REGRAS ESPECIAIS");
        System.out.println("=======================================");
        System.out.println("Regra 1 - Combo de jutsus:");
        System.out.println("  Usar jutsus diferentes em turnos seguidos dá um bônus de dano ao segundo jutsu.");
        System.out.println("  Atacar ou defender no meio quebra a sequência.\n");
        System.out.println("Regra 2 - Força no limite:");
        System.out.println("  Com menos de 25% de vida, seus jutsus causam dano adicional.\n");
        System.out.println("Regra 3 - Recuperação única:");
        System.out.println("  A ação de recuperar chakra só pode ser usada uma vez por batalha.\n");
        System.out.println("Cada ninja tem uma vantagem que modifica uma dessas regras. Conheça os personagens a seguir!");
        pausarTextos();

        //contar as histórias
        Jogador[] personagens = {new Naruto(), new Sasuke(), new Gaara()};
        for (Jogador p : personagens) {
            p.contarHistoria();
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
            pausarTextos();
        }

        //pra escolher os personagens
        for (int i = 1; i <= 2; i++) {
            jogadores.add(escolherPersonagem(i));
        }

        //mostra os dois jogadores
        return jogadores;
    }

    private Jogador escolherPersonagem(int numeroJogador) {
        while (true) {
            System.out.println("\nJogador " + numeroJogador + ", escolha o seu ninja:");
            System.out.println("1 - Naruto Uzumaki");
            System.out.println("2 - Sasuke Uchiha");
            System.out.println("3 - Gaara");
            System.out.println("Escolha: ");

            int id;
            try {
                id = Integer.parseInt(Jogador.input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, digite um número de 1 a 3.");
                continue;
            }

            switch (id) {
                case 1:
                    if (Jogador.setPersonagem(1, "Naruto Uzumaki")) {
                        return new Naruto();
                    }
                    System.out.println("Esse personagem já foi escolhido!");
                    break;

                case 2:
                    if (Jogador.setPersonagem(2, "Sasuke Uchiha")) {
                        return new Sasuke();
                    }
                    System.out.println("Esse personagem já foi escolhido!");
                    break;

                case 3:
                    if (Jogador.setPersonagem(3, "Gaara")) {
                        return new Gaara();
                    }
                    System.out.println("Esse personagem já foi escolhido!");
                    break;

                default:
                    System.out.println("Opção inexistente. Escolha de 1 a 3.");
            }
        }
    }

    @Override
    public void jogarTurno(Jogador atual, Jogador adversario) {
        atual.pensarEstrategia();
        atual.aplicarEstrategia(adversario);
    }

    @Override
    public boolean jogoAcabou() {
        for (Jogador j : jogadores) {
            if (!j.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public Jogador pontuacao() {
        Jogador j1 = jogadores.get(0);
        Jogador j2 = jogadores.get(1);

        if (!j1.estaVivo() && !j2.estaVivo()) {
            return null; // empatou
        }

        if (!j1.estaVivo()) {
            return j2;
        }

        if (!j2.estaVivo()) {
            return j1;
        }
        return null; //ninguém morreu ainda
    }

    public void mostrarResultado() {
        Jogador vencedor = pontuacao();
        System.out.println("=======================================");
        if (vencedor == null) {
            System.out.println("  EMPATE! os dois ninjas caíram.");
        } else {
            System.out.println("  " + vencedor.getNome() + " venceu o duelo!");
            System.out.println("  HP restante: " + vencedor.getHp());
        }
        System.out.println("=======================================");
    }

    public boolean perguntarNovaPartida() {
        while (true) {
            System.out.println("\n Jogar novamente? (s/n): ");
            String resposta = Jogador.input.nextLine().trim().toLowerCase();
            if (resposta.equals("s")) {
                return true;
            }
            if (resposta.equals("n")) {
                return false;
            }
            System.out.println("Resposta inválida, digite s ou n.");
        }
    }

    private void pausarTextos() {
        System.out.println("\n[Pressione ENTER para continuar]");
        Jogador.input.nextLine();
    }
}
