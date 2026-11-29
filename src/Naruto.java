public final class Naruto extends Jogador {
    public Naruto(){
        super("Naruto Uzumaki", 120,100 );
        jutsus.add(new Jutsu("Rasengan", 30,35));
        jutsus.add(new Jutsu("Clone das sombras", 20,25));
    }

    @Override
    public void contarHistoria(){
        System.out.println("Naruto Uzumaki nasceu na Vila Oculta da Folha e teve uma infância difícil. " +
                "Quando ainda era bebê, a Raposa de Nove Caudas foi selada em seu corpo, fazendo com que os moradores da vila o rejeitassem e o tratassem como uma ameaça.");
        System.out.println("Crescendo sozinho, Naruto passou a fazer travessuras para chamar atenção, mas nunca abandonou seu maior sonho de se tornar Hokage e conquistar o respeito de todos.");
        modificarRegra();

    }

    @Override
    public void modificarRegra(){
        System.out.println("Regra modificada: bônus de 15% de dano ao usar jutsus diferentes em turnos consecutivos.");
    }
}
