# Fliperama em Java — MeuApp v5.0

## 1. Sobre o projeto

O Fliperama em Java é um programa de terminal desenvolvido para a disciplina **2026-PCAP**. Ele possui cinco jogos e permite cadastrar jogadores, consultar partidas, alterar e excluir cadastros e visualizar um ranking.

**Autor:** Rafael Glinski de Oliveira

## 2. Requisitos

- JDK instalado.
- Terminal com acesso aos comandos `java` e `javac`.

O projeto utiliza apenas recursos da biblioteca padrão do Java.

## 3. Como executar

Na pasta principal do repositório, execute:

```bash
bash fliperama-java/executar.sh
```

Se o terminal já estiver dentro da pasta `fliperama-java`, execute:

```bash
bash executar.sh
```

O script compila os arquivos Java, inicia o programa e remove os arquivos `.class` ao terminar.

## 4. Arquivos

- `Fliperama.java`: contém o menu, os jogos e as operações de cadastro, consulta, alteração, exclusão, ranking e salvamento.
- `Jogador.java`: representa um jogador e guarda seu apelido e a quantidade de partidas.
- `executar.sh`: compila e executa o programa.
- `.gitignore`: impede o envio de arquivos compilados e de dados locais.
- `README.md`: apresenta as instruções e explica o projeto.

## 5. Opções do menu

| Opção | O que faz |
|---|---|
| 1 — Adivinhe o Número | O jogador tenta acertar um número sorteado entre 1 e 100. |
| 2 — Cadastrar jogador | Adiciona um apelido que ainda não esteja cadastrado. |
| 3 — Listar jogadores | Mostra os apelidos, as partidas e o total de jogadores. |
| 4 — Excluir jogador | Exclui um cadastro depois da confirmação. |
| 5 — Cara ou Coroa | O jogador escolhe um lado da moeda e compara com o resultado sorteado. |
| 6 — UNO simplificado | Jogo de cartas por cor ou número, contra o computador. |
| 7 — Pedra, Papel e Tesoura | Disputa uma rodada contra o computador. |
| 8 — Alterar apelido | Permite trocar o apelido de um jogador. |
| 9 — Par ou Ímpar | O resultado depende da soma do número escolhido com o número do computador. |
| 10 — Ranking | Mostra os jogadores ordenados pela quantidade de partidas. |
| 0 — Salvar e sair | Salva os dados e encerra o programa. |

É necessário cadastrar um jogador antes de iniciar uma partida.

## 6. Como os dados são organizados

Os jogadores ficam em uma lista do tipo `ArrayList<Jogador>`. Cada objeto da classe `Jogador` possui:

- `apelido`: nome usado para identificar o jogador.
- `partidas`: quantidade de partidas registradas.

A busca compara os apelidos usando `equals()`. O método `size()` informa quantos jogadores existem na lista. O ranking usa uma cópia da lista para organizar os jogadores pela quantidade de partidas, sem alterar a ordem do cadastro original.

## 7. Salvamento em CSV

Os dados são guardados no arquivo `jogadores.csv`. Quando o programa inicia, ele tenta carregar os cadastros existentes. Ao cadastrar, alterar, excluir ou terminar uma partida, os dados são salvos novamente.

Cada linha contém o apelido e a quantidade de partidas, separados por vírgula. Exemplo:

```csv
Rafael,3
```

O arquivo é criado na pasta em que o programa está sendo executado e não precisa ser enviado ao GitHub.

## 8. Diferença entre `==` e `equals()`

Em Java, `==` verifica se duas referências apontam para o mesmo objeto. Já `equals()` pode comparar o conteúdo dos objetos. Como a busca precisa comparar o texto dos apelidos, o programa usa `equals()`.

## 9. Apoio utilizado

Foram utilizadas ferramentas de apoio, incluindo inteligência artificial, durante a revisão e a organização do projeto. O estudante deve conhecer o código e conseguir explicar seu funcionamento.
