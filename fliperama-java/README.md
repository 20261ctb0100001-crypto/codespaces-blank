# Fliperama em Java — MeuApp v5.0

## 1. Sobre o projeto

Fliperama desenvolvido em Java para a disciplina 2026-PCAP. O programa funciona pelo terminal e reúne jogos, cadastro e gerenciamento de jogadores, ranking e salvamento dos dados em arquivo CSV.

## 2. Como compilar e executar

É necessário ter o JDK instalado. Dentro desta pasta, execute:

```bash
javac -Xlint:all *.java
java Fliperama
```

Os arquivos `.class` são gerados localmente e ignorados pelo Git.

## 3. Arquivos

- `Fliperama.java`: menu, jogos, cadastro, gerenciamento, ranking e leitura/gravação do CSV.
- `Jogador.java`: classe com os atributos `apelido` e `partidas`.
- `.gitignore`: ignora arquivos compilados `.class`.
- `README.md`: documentação e instruções.

## 4. Menu e funcionalidades

1. **Adivinhe o Número:** sorteia um número de 1 a 100 e informa se o palpite deve ser maior ou menor.
2. **Cadastrar jogador:** cria um jogador com zero partidas; não aceita apelido vazio ou repetido.
3. **Listar jogadores:** mostra apelidos, partidas e total de jogadores.
4. **Excluir jogador:** permite excluir um cadastro após confirmação.
5. **Cara ou Coroa:** disputa uma rodada contra o sorteio da moeda.
6. **UNO simplificado:** jogo de cartas por cores e números contra o computador, com limite de rodadas.
7. **Pedra, Papel e Tesoura:** disputa uma rodada contra o computador.
8. **Alterar apelido:** modifica o apelido sem permitir duplicatas.
9. **Par ou Ímpar:** soma o número escolhido pelo jogador com o número do computador.
10. **Ranking:** ordena os jogadores pela quantidade de partidas concluídas.
0. **Salvar e sair:** grava os dados e encerra o programa.

## 5. Organização e conceitos de Java

- Os jogadores são armazenados em um `ArrayList<Jogador>`.
- A classe `Jogador` mantém os atributos `apelido` e `partidas`.
- A busca de apelidos utiliza `equals()`.
- O método `size()` é usado para consultar a quantidade de jogadores.
- A entrada numérica é validada antes de ser utilizada.
- As partidas concluídas atualizam o contador do jogador.

## 6. Persistência

Os jogadores são carregados do arquivo `jogadores.csv` ao iniciar. Cadastros, alterações, exclusões e partidas concluídas são salvos no mesmo arquivo. O CSV fica na pasta em que o programa é executado.

## 7. Uso de ferramentas de apoio

O ChatGPT foi utilizado como apoio para revisar a organização do código e preparar a documentação. O estudante deve compreender e validar o programa antes da entrega.
