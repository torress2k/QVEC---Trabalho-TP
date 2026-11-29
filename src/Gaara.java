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
}
