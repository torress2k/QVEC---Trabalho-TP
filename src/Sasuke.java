public final class Sasuke extends Jogador{
    public Sasuke(String nome, int hpMaximo, int chakraMaximo) {
        super(nome, hpMaximo, chakraMaximo);
        jutsus.add(new Jutsu("Chidori", 35, 40));
        jutsus.add(new Jutsu("Bola de Fogo", 25, 25));
    }

    @Override
    public void contarHistoria(){
        System.out.println("Sasuke Uchiha nasceu na Vila Oculta da Folha, membro do clã Uchiha, um dos clãs mais renomados da aldeia." +
                "Durante sua infância, seu irmão mais velho, o qual ele adimirava muito, assasinou praticamente todo o clã, incluindo seus próprios pais.");
        System.out.println("Após sobreviver ao massacre, Sasuke passou a viver movido pelo desejo de vingança, determinado a ficar forte o suficiente" +
                " para matar o seu irmão.");
        System.out.println("Após se formar na Academia Ninja, entrou para o Time 7, ao lado de Naruto e Sakura, sob a liderança de Kakashi. Agora, participa do Exame Chūnin buscando testar suas habilidades e se aproximar" +
                "de seu objetivo de vingar o clã Uchiha.");
        modificarRegra();
    }

    @Override
    public void modificarRegra(){
        System.out.println("Regra modificada: o dano adicional dos jutsus é ativado com menos de 40% de vida (em vez de 25%).");
    }

}
