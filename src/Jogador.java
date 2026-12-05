import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public abstract class Jogador {

    //personagens já escolhidos
    private static final Map<Integer, String> personagensEscolhidos = new HashMap<>();

    public static boolean setPersonagem(int idPersonagem, String nomePersonagem) {
        if (personagensEscolhidos.containsKey(idPersonagem)) {
            return false; // personagem ja foi escolhido
        }
        personagensEscolhidos.put(idPersonagem, nomePersonagem);
        return true; // conseguiu setar o personagem
    }

    public static void resetarEscolhas() {
        personagensEscolhidos.clear(); // remove geral
    }

    //scanner
    protected static final Scanner input = new Scanner(System.in);

    protected String nome;
    protected int hp; //pontos de vida atual
    protected int hpMaximo; //pontos de vida máximo
    protected int chakra;
    protected int chakraMaximo;
    protected boolean defendendo;
    protected boolean jaRecuperouChakra;
    protected List<Jutsu> jutsus = new ArrayList<>();
    protected Jutsu ultimoJutsu;

    //pra usar no pensarEstrategia()
    protected int acaoEscolhida; // 1 = ataque, 2 = jutsu, 3 = defender, 4 = recuperar chakra
    protected Jutsu jutsuEscolhido;

    //construtor
    protected Jogador(String nome, int hpMaximo, int chakraMaximo) {
        this.nome = nome;
        this.hpMaximo = hpMaximo;
        this.hp = hpMaximo;
        this.chakraMaximo = chakraMaximo;
        this.chakra = chakraMaximo;
    }

    //metodos abstratos
    public abstract void contarHistoria();

    public abstract void modificarRegra();

    public boolean estaVivo() {
        return hp > 0;
    }

    public void receberDano(int dano) {
        if (defendendo) {
            dano /= 2;
            defendendo = false;
            System.out.println(nome + " defendeu e reduziu o dano pela metade!");
        }
        hp = Math.max(0, hp - dano); //pro hp não ficar negativo se o dano for maior que o hp do personagem
        System.out.println(nome + " recebeu " + dano + " de dano. HP: " + hp + "/" + hpMaximo);
    }

    public void atacar(Jogador adversario) {
        //testando taijutsu
        int dano = 20;
        System.out.println(nome + " usou taijutsu!");
        if(ataqueFalhou()){
            System.out.println("Mas errou o ataque!");
            return;
        }

        if (ataqueCritico()){
            dano = (int) Math.round(dano * 1.5);
            System.out.println("Ataque crítico!");
        }
        adversario.receberDano(dano);
    }
    //regras

    private static double bonus_lowhp = 0.20; // regra 2: +20% de dano

    protected double getBonusJutsuDiferente(){
        return 0.10; //regra 1: +10% de dano
    }

    protected double getVidaBaixa(){
        return 0.25;  //regra 2: vale com menos de 25% de vida
    }

    public void usarJutsu(Jutsu jutsu, Jogador adversario) {
        chakra -= jutsu.getCustoChakra();
        System.out.println(nome + " usou: " + jutsu.getNome() + "!");

        //Se o jutsu falhar o chakra continua sendo perdido
        if(ataqueFalhou()){
            System.out.println("Mas o jutsu falhou!");
            ultimoJutsu = jutsu;
            return;
        }

        double multilplicador = 1.0;

        //regra 1: jutsus diferentes
        if(ultimoJutsu != null && !ultimoJutsu.getNome().equals(jutsu.getNome())){
            multilplicador += getBonusJutsuDiferente();
            System.out.println("Combo! Jutsus diferentes em sequência causam dano extra!");
        }

        //regra 2: pouca vida
        if(hp < (hpMaximo * getVidaBaixa())){
            multilplicador += bonus_lowhp;
            System.out.println(nome + " está no limite e luta com mais força!");
        }

        int dano = (int) Math.round(jutsu.getDano() * multilplicador);

        if(ataqueCritico()){
            dano = (int) Math.round(dano * 1.3);
            System.out.println("Ataque crítico!");
        }

        adversario.receberDano(dano);
        ultimoJutsu = jutsu; //pra ajudar com a regra de usar jutsus diferentes em sequencia dar mais dano
    }

    public boolean recuperarChakra() {
        if (jaRecuperouChakra) {
            System.out.println(nome + " já recuperou chakra nesta batalha!");
            return false;
        }
        chakra = Math.min(chakraMaximo, chakra + 30);
        jaRecuperouChakra = true;
        System.out.println(nome + " recuperou chakra. Chakra: " + chakra + "/" + chakraMaximo);
        return true;
    }

    public void defender() {
        defendendo = true;
        System.out.println(nome + " está se defendendo!");
    }

    public void pensarEstrategia() {
        while (true) {
            System.out.println("\nVez de " + nome + " | HP: " + hp + "/" + hpMaximo + " | Chakra: " + chakra + "/" + chakraMaximo);
            System.out.println("1 - Taijutsu");
            System.out.println("2 - Jutsu");
            System.out.println("3 - Defender");
            System.out.println("4 - Recuperar Chakra");
            System.out.print("Escolha: ");

            int opcao;
            try {
                opcao = Integer.parseInt(input.nextLine().trim()); // o trim é pra deixar limpo tipo " 67 " vira "67"
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, digite um número de 1 a 4.");
                continue;
            }

            switch (opcao) {
                case 1:
                    acaoEscolhida = 1;
                    return;

                case 2:
                    Jutsu j = escolherJutsu();
                    if (j != null) {
                        acaoEscolhida = 2;
                        jutsuEscolhido = j;
                        return;
                    }
                    break;
                case 3:
                    acaoEscolhida = 3;
                    return;

                case 4:
                    if (jaRecuperouChakra) {
                        System.out.println("Você já recuperou chakra nesta batalha!");
                    } else {
                        acaoEscolhida = 4;
                        return;
                    }
                    break;

                default:
                    System.out.println("Opção inexistente. Escolha de 1 a 4.");
            }
        }
    }

    public void aplicarEstrategia(Jogador adversario) {
        switch (acaoEscolhida) {
            case 1:
                atacar(adversario);
                break;

            case 2:
                usarJutsu(jutsuEscolhido, adversario);
                break;
            case 3:
                defender();
                break;

            case 4:
                recuperarChakra();
                break;
        }
        if(acaoEscolhida != 2){
            ultimoJutsu = null; //reseta o combo caso o jogador não use dois jutsus seguidos.
        }
    }

    private Jutsu escolherJutsu() {
        for (int i = 0; i < jutsus.size(); i++) {
            System.out.println((i + 1) + " - " + jutsus.get(i));
        }
        System.out.println("0 - Voltar");
        System.out.print("Escolha o jutsu: ");
        try {
            int idx = Integer.parseInt(input.nextLine().trim());
            if (idx == 0) {
                return null;
            }
            Jutsu j = jutsus.get(idx - 1);
            if (chakra < j.getCustoChakra()) {
                System.out.println("Chakra insuficiente!");
                return null;
            }
            return j;
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Jutsu inválido!");
            return null;
        }
    }

    //uso do criarNumeroAleatorio
    public boolean ataqueFalhou(){
        return Jogo.criarNumeroAleatorio() <= 10; // 10%
    }

    public boolean ataqueCritico(){
        return Jogo.criarNumeroAleatorio() <= 10; // 15%
    }

    public String getNome() {
        return nome;
    }

    public int getHp() {
        return hp;
    }

    public int getChakra() {
        return chakra;
    }
}
