# Quem venceria o Exame Chunin?

## Sobre o jogo

- Jogo de batalha por turnos, jogado no terminal;
- Multiplayer de 2 jogadores, no mesmo computador;
- Feito em Java, para a disciplina de Técnicas de Programação;
- Inspirações: sistema de batalhas do Pokémon Fire Red e o universo de Naruto.

## História

Durante o Exame Chunin do Naruto Clássico, Orochimaru invadiu Konoha e interrompeu as lutas finais do torneio. Com isso, nunca descobrimos quem seria o grande vencedor daquela edição. Entre os principais candidatos ao título estavam Naruto, Sasuke e Gaara. Neste jogo, dois jogadores escolhem seus ninjas e resolvem a disputa em um duelo.

## Personagens

### Naruto Uzumaki

- Idade: 12 anos
- Descrição: ninja da Vila Oculta da Folha, movido pela vontade do fogo. Estilo ofensivo e versátil.
- Modifica qual regra: regra 1. Recebe um bônus de dano maior (15%) ao usar jutsus diferentes em turnos consecutivos.

### Sasuke Uchiha

- Idade: 12 anos
- Descrição: ninja da Vila Oculta da Folha e membro do clã Uchiha, conhecido pela inteligência, velocidade e pelo Sharingan.
- Modifica qual regra: regra 2. O dano adicional dos jutsus é ativado com menos de 40% de vida, em vez dos 25% normais.

### Gaara

- Idade: 12 anos
- Descrição: ninja da Vila Oculta da Areia, controla a areia e possui uma defesa extremamente poderosa.
- Modifica qual regra: regra 3. Ao usar a ação de recuperar chakra, pode escolher entre recuperar chakra normalmente ou criar uma proteção de areia que reduz em 50% o dano dos dois ataques seguintes.

## Batalhas

Por turnos, alternando entre os jogadores.

- Fluxo geral:
  1. Cada jogador escolhe um ninja diferente (um personagem escolhido não pode ser repetido);
  2. O jogador da vez vê seu HP e chakra, e escolhe uma ação;
  3. A ação é aplicada e a vez passa para o outro jogador;
  4. O processo se repete até que um dos ninjas fique sem pontos de vida.
- Desfecho: vence quem ainda tiver pontos de vida. Ao final, é possível iniciar uma nova partida.

## Regras

### Ações do turno

| Opção | Ação | Efeito |
|---|---|---|
| 1 | Ataque básico | Causa dano sem gastar chakra |
| 2 | Jutsu | Gasta chakra para causar mais dano |
| 3 | Defender | Reduz o dano do próximo ataque recebido |
| 4 | Recuperar chakra | Recupera parte do chakra (uma vez por batalha) |

### Regras especiais

1. **Combo de jutsus:** usar jutsus diferentes em turnos seguidos dá bônus de dano ao segundo jutsu. Atacar ou defender no meio quebra a sequência.
2. **Força no limite:** com menos de 25% de vida, os jutsus causam dano adicional.
3. **Recuperação única:** a ação de recuperar chakra só pode ser usada uma vez por partida.

### Eventos aleatórios

- Os ataques podem falhar;
- Os ataques podem causar golpe crítico.

## Como executar

Requisito: JDK 17 ou superior.

- **IntelliJ:** abra o projeto e execute a classe `Main`.

## Estrutura do projeto

| Arquivo | Descrição |
|---|---|
| `Main.java` | Ponto de entrada e loop de turnos |
| `Jogo.java` | Interface com os métodos obrigatórios do jogo |
| `JogoChuunin.java` | Implementação do jogo: início, turnos, fim e resultado |
| `Jogador.java` | Superclasse abstrata com atributos e ações comuns |
| `Naruto.java`, `Sasuke.java`, `Gaara.java` | Personagens (subclasses `final` de `Jogador`) |
| `Jutsu.java` | Habilidade com nome, custo de chakra e dano |

## Autor

- Lucas Torres
