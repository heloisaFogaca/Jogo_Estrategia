# Senhor dos Anéis: Jogo de Estratégia em Turnos

Jogo de estratégia por turnos, jogado no terminal, inspirado em O Senhor dos Anéis. Dois jogadores escolhem um mago, posicionam-se num tabuleiro com torres e se enfrentam usando poderes elementais.

Projeto feito para praticar **programação orientada a objetos em Java**: herança, classes abstratas, polimorfismo e encapsulamento.

## Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?logo=intellijidea&logoColor=white)

## Magos

| Mago | Vida | Poderes |
| --- | --- | --- |
| Gandalf | 150 | Ataque (18), Fogo, Relâmpago |
| Saruman | 140 | Ataque (20), Gelo, Mente |
| Galadriel | 130 | Ataque (15), Luz, Telepatia |

Cada poder tem um elemento, um dano e uma quantidade de turnos de congelamento:

| Poder | Dano | Congelamento |
| --- | --- | --- |
| Fogo | 25 | 2 turnos |
| Relâmpago | 30 | 3 turnos |
| Gelo | 30 | 3 turnos |
| Luz | 35 | 5 turnos |
| Mente | 25 | 2 turnos |
| Telepatia | 2 | 2 turnos |

## Como funciona

1. Cadastre dois jogadores no menu
2. Cada jogador escolhe um mago e recebe uma cor (branco ou preto)
3. O tabuleiro é montado com torres de cada cor
4. A cada turno, o jogador escolhe um poder para atacar o adversário
5. Vence quem zerar a vida do mago adversário

## Estrutura

```
src/
├── Main.java          # menu e loop do jogo
├── Partida.java       # controle de rodadas e turnos
├── Tabuleiro.java     # posições e torres
├── Jogador.java
├── Mago.java          # classe abstrata dos magos
│   ├── MagoGandalf.java
│   ├── MagoSaruman.java
│   └── MagoGaladriel.java
├── Poder.java         # classe abstrata dos poderes
│   └── Fogo, Gelo, Luz, Relampago, Mente, Telepatia, DanoPadrao
└── Unidade.java       # base das unidades do tabuleiro (Torre)
```

## Como rodar

Pré-requisito: Java 17 ou superior.

```bash
cd src
javac *.java
java Main
```

Ou abra a pasta no IntelliJ IDEA e execute a classe `Main`.

## Testes

Os testes ficam na pasta `test/` e usam **JUnit 4**. Eles conferem a vida e os poderes de cada mago, o dano de cada poder e se os ataques tiram a vida certa do adversário.

No IntelliJ: marque a pasta `test` como *Test Sources Root*, adicione o JUnit 4 ao projeto (a IDE oferece isso ao abrir um teste) e rode com o botão de play.

Pelo terminal, com os jars `junit-4.13.2.jar` e `hamcrest-core-1.3.jar` na pasta `lib/`:

```bash
javac -cp "lib/*" -d build src/*.java test/*.java
java -cp "build:lib/*" org.junit.runner.JUnitCore PoderTest MagoTest
```

---

Desenvolvido por [Heloísa Fogaça](https://github.com/heloisaFogaca).
