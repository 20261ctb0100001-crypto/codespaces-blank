# Fliperama em C++ (MeuApp v4.0)

## 1. O que e

Este programa e a versao em C++ do Fliperama desenvolvido anteriormente em C na disciplina 2026-PCAP. Ele permite cadastrar jogadores, jogar contra o computador, consultar o ranking e guardar os dados em um arquivo CSV.

O programa possui os jogos Adivinhe o Numero, Cara ou Coroa, UNO simplificado, Pedra, Papel e Tesoura e Par ou Impar. Tambem permite listar, alterar e excluir jogadores.

O ChatGPT foi usado como apoio para adaptar o codigo para C++, revisar o funcionamento e organizar este README. O estudante deve compreender e revisar o codigo entregue.

## 2. Como compilar e rodar

Dentro da pasta `fliperama-cpp`, execute:

```bash
g++ -std=c++11 -Wall -Wextra -pedantic -Werror fliperama.cpp -o fliperama
./fliperama
```

A compilacao deve terminar sem avisos ou erros. O executavel `fliperama` e gerado localmente e nao deve ser enviado ao GitHub.

## 3. Arquivos

- `fliperama.cpp`: menu, cadastro, jogos, ranking e funcoes de leitura e gravacao.
- `jogadores.csv`: apelidos e quantidade de partidas de cada jogador, separados por virgula.
- `README.md`: instrucoes, comparacao entre C e C++ e autoavaliacao.
- `.gitignore`: impede que o executavel compilado seja enviado ao repositorio.

## 4. C x C++: o que mudou

| Operacao | Arquivo C: `fliperama.c` | Arquivo C++: `fliperama.cpp` |
|---|---|---|
| Buscar/comparar apelido | linhas 39–42: funcao `buscar` com `strcmp` | linhas 74–78: funcao `buscar` com `==` para comparar strings |
| Cadastrar jogador | linhas 139–164: funcao `cadastrar`; grava com `strcpy` na linha 160 | linhas 131–148: funcao `cadastrar`; adiciona com `push_back` nas linhas 144–145 |
| Listar jogadores | linha 167: inicio de `listar` | linha 151: inicio de `listar` |
| Excluir jogador | linha 181: inicio de `excluir` | linha 165: inicio de `excluir` |
| Salvar CSV | linhas 125–136: funcao `salvar`, usando `fopen` e `fprintf` | linhas 84–97: funcao `salvar`, usando `ofstream` |
| Carregar CSV | linha 92: inicio de `carregar`, usando `fopen` | linha 98: inicio de `carregar`, usando `ifstream` |
| Ranking | Esta versao C nao possui a funcao `ranking` | linha 462: inicio de `ranking` |

Os numeros indicam onde cada funcao ou operacao aparece nas versoes atuais dos arquivos deste repositorio. Se o codigo for alterado, as linhas podem mudar.

Na versao C++, os dois vectors precisam manter a mesma posicao para que cada apelido continue associado ao numero correto de partidas.

## 5. O que o C++ decidiu por mim

Ao adaptar o projeto para C++, algumas escolhas da linguagem mudaram a forma de organizar o programa:

1. **Strings:** usei `string` para guardar e comparar apelidos, em vez de manipular arrays de caracteres com funcoes como `strcmp` e `strcpy`.
2. **Vectors:** usei dois vectors paralelos, um para apelidos e outro para partidas. Por isso, cadastro e exclusao precisam alterar os dois na mesma posicao.
3. **Referencias:** as funcoes que recebem os vectors por referencia podem modificar os dados originais, sem trabalhar apenas com copias.
4. **Arquivos:** usei `ifstream` para leitura e `ofstream` para gravacao do CSV.
5. **Ranking:** a funcao cria uma lista de indices para ordenar a classificacao sem alterar a ordem original dos vectors.

Essas escolhas facilitam algumas tarefas, mas tambem exigem cuidado para manter os dois vectors sincronizados. O ChatGPT foi utilizado como apoio na adaptacao e revisao; preciso conseguir explicar cada uma dessas decisoes e demonstrar o funcionamento do programa.

## 6. Autoavaliacao

| Criterio | Minha reflexao | Onde conferir |
|---|---|---|
| Estrutura, compilacao e Git | Preciso verificar a compilacao e manter os arquivos-fonte separados dos executaveis. | Secao 2 e historico do repositorio. |
| Cadastro e vectors | O cadastro precisa adicionar apelido e partidas na mesma posicao. | Funcao `cadastrar`, linhas 131 e 144–145. |
| Jogos e operacoes | O menu reune os jogos e as operacoes de cadastro. | Menu e funcoes de cada jogo. |
| Persistencia e ranking | O CSV preserva os dados; o ranking usa indices para nao reordenar os cadastros originais. | Funcoes `salvar`, `carregar` e `ranking`. |
| Documentacao | A tabela e as explicacoes devem ser conferidas com o codigo atual. | Este README. |

Esta autoavaliacao registra o que preciso conferir e explicar; nao representa uma nota atribuida pelo professor.
