# Fliperama em Java — MeuApp v5.0

## 1. Sobre o projeto

O Fliperama em Java é um programa de terminal desenvolvido para a disciplina **2026-PCAP**. Ele reúne cinco jogos e recursos para cadastrar e gerenciar jogadores, acompanhar partidas e manter os dados salvos em um arquivo CSV.

**Autor:** Rafael Glinski de Oliveira

## 2. Requisitos

- JDK (Java Development Kit) instalado.
- Terminal ou ambiente de desenvolvimento com acesso ao compilador `javac`.

O projeto utiliza recursos da biblioteca padrão do Java e não precisa de bibliotecas externas.

## 3. Como executar

Para executar o Fliperama e apagar automaticamente os arquivos `.class` ao sair do jogo, use o script `executar.sh`.

**Se o terminal estiver na pasta principal do repositório**, execute:

```bash
bash fliperama-java/executar.sh
```

**Se o terminal já estiver dentro da pasta `fliperama-java`**, execute:

```bash
bash executar.sh
```

O script entra na pasta do projeto, compila os arquivos com `javac -Xlint:all *.java`, inicia o programa com `java Fliperama` e remove os arquivos `.class` automaticamente quando o programa termina, inclusive se a compilação apresentar erro.

## 4. Arquivos do projeto

- `Fliperama.java`: classe principal, menu, jogos, cadastro, gerenciamento, ranking e persistência dos dados.
- `Jogador.java`: classe que representa cada jogador e guarda seu apelido e a quantidade de partidas.
- `executar.sh`: compila, inicia o programa e remove os arquivos `.class` ao encerrar.
- `.gitignore`: evita que os arquivos compilados `.class` sejam enviados ao Git.
- `README.md`: documentação do projeto.

## 5. Menu e funcionalidades

| Opção | Funcionalidade |
|---|---|
| 1 | **Adivinhe o Número:** o programa sorteia um número de 1 a 100; o jogador tenta acertar e recebe dicas para escolher um número maior ou menor. |
| 2 | **Cadastrar jogador:** cadastra um apelido; não aceita apelido vazio, com vírgula ou já utilizado. |
| 3 | **Listar jogadores:** exibe os jogadores cadastrados, suas quantidades de partidas e o total de jogadores. |
| 4 | **Excluir jogador:** permite escolher um jogador e pede confirmação antes de excluir. |
| 5 | **Cara ou Coroa:** o jogador escolhe um lado da moeda e disputa uma rodada contra o sorteio. |
| 6 | **UNO simplificado:** jogo contra o computador com cartas de quatro cores e números de 0 a 9. É possível jogar uma carta compatível pela cor ou pelo número, comprar cartas ou sair; a partida tem limite de 20 rodadas. |
| 7 | **Pedra, Papel e Tesoura:** o jogador escolhe uma opção e disputa uma rodada contra o computador. |
| 8 | **Alterar apelido:** permite selecionar um jogador e trocar seu apelido, sem duplicar o de outro cadastro. |
| 9 | **Par ou Ímpar:** o jogador escolhe par ou ímpar e um número de 0 a 10; o resultado é definido pela soma com o número sorteado para o computador. |
| 10 | **Ranking:** apresenta os jogadores em ordem decrescente de partidas registradas. |
| 0 | **Salvar e sair:** salva os dados e encerra o programa. |

Para jogar, é necessário ter pelo menos um jogador cadastrado. O apelido informado ao iniciar um jogo deve corresponder a um cadastro existente.

## 6. Organização do código

- Os jogadores são armazenados em uma coleção `ArrayList<Jogador>`.
- A classe `Jogador` mantém os atributos `apelido` e `partidas`.
- A busca de jogadores compara os apelidos com `equals()`.
- O método `size()` é utilizado para consultar a quantidade de jogadores.
- A entrada de números é validada antes de ser utilizada.
- As partidas concluídas atualizam o contador do jogador.
- O ranking utiliza uma cópia da lista para ordenar os jogadores pela quantidade de partidas.

## 7. Salvamento dos dados (CSV)

O programa utiliza o arquivo `jogadores.csv` para guardar os cadastros. Ao iniciar, tenta carregar os dados desse arquivo. Se ele ainda não existir, o programa começa com a lista vazia.

Cada linha do arquivo contém o apelido e a quantidade de partidas, separados por vírgula. Por exemplo:

```csv
Rafael,3
```

Os dados são salvos após alterações nos jogadores e partidas, e também ao escolher a opção **0 — Salvar e sair**. O arquivo é criado na pasta de trabalho em que o programa é executado.

## 8. Comparação entre `==` e `equals()`

O operador `==` compara se duas variáveis de referência apontam para o mesmo objeto. Para comparar o conteúdo dos apelidos (`String`), o programa utiliza `equals()`, que verifica se os textos possuem os mesmos caracteres. Por isso, a busca de jogadores usa `jogadores.get(i).apelido.equals(procurado)`.

## 9. Uso de ferramentas de apoio

Uma ferramenta de inteligência artificial (IA) foi utilizada como apoio na revisão do código e na organização desta documentação. O funcionamento do programa foi compilado e iniciado no ambiente de desenvolvimento; os testes das opções do menu devem ser conferidos pelo estudante.
