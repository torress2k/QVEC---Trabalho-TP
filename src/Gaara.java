public final class Gaara extends Jogador {
    public Gaara() {
        super("Gaara", 130, 90);
        jutsus.add(new Jutsu("Caixão de Areia", 30, 30));
        jutsus.add(new Jutsu("Tsunami de Areia", 25, 26));
    }

    @Override
    public void contarHistoria() {
        System.out.println("\nGaara nasceu na Vila Oculta da Areia e teve Shukaku, a besta de uma cauda, " +
                "selada em seu corpo ainda antes de nascer. ");
        System.out.println("Por causa disso, cresceu sendo temido e rejeitado até mesmo pelas pessoas mais próximas.");
        System.out.println("Após uma experiência traumática envolvendo seu tio Yashamaru, na qual ele tentou assasiná-lo por ordem do Quarto Kazekage(Pai do Gaara),");
        System.out.println("Gaara passou a acreditar que só poderia viver por si mesmo, desenvolvendo uma personalidade fria e violenta.");
        System.out.println("Com habilidades extraordinárias de manipulação da areia, tornou-se um dos ninjas mais temidos de sua vila.");
        System.out.println("Agora, participa do Exame Chuunin ao lado de seus irmãos, Temari e Kankuro, representando a Vila Oculta da Areia.\n");
        modificarRegra();
    }

    @Override
    public void modificarRegra() {
        System.out.println("Regra modificada: em vez de recuperar chakra, pode escolher criar uma "
                + "proteção de areia que reduz em 50% o dano nos dois turnos seguintes.");
    }

    private int protecaoAreia = 0; //quantos ataques ainda serão reduzidos

    @Override
    public boolean recuperarChakra() {
        if (jaRecuperouChakra) {
            System.out.println(nome + " já recuperou chakra nesta batalha!");
            return false;
        }
        while (true){
            System.out.println("\nO que " + nome + " quer fazer?");
            System.out.println("1 - Recuperar chakra");
            System.out.println("2 - Proteção de areia(reduz 50% do dano nos próximos dois ataques)");
            System.out.println("Escolha:");

            int opcao;
            try{
                opcao = Integer.parseInt(Jogador.input.nextLine().trim());
            }catch (NumberFormatException e){
                System.out.println("Entrada inválida. Digite 1 ou 2.");
                continue;
            }

            switch (opcao){
                case 1:
                    return super.recuperarChakra();

                case 2:
                    protecaoAreia = 2; //quantos ataques ainda vai durar
                    jaRecuperouChakra = true;
                    System.out.println(nome + " cobriu o corpo com uma proteção de areia!");
                    return true;

                default:
                    System.out.println("Opção inexistente. Digite 1 ou 2.");
            }
        }
    }

    @Override
    public void receberDano(int dano) {
        if(protecaoAreia > 0){
            dano /= 2;
            protecaoAreia--;
            System.out.println("A proteção de areia reduziu o dano em 50%!");
        }
        super.receberDano(dano);
    }
}
