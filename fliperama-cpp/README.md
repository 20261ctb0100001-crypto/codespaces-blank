# Fliperama em C++ — MeuApp v4.0

## 1. Sobre o projeto

Este programa é a versão em C++ do Fliperama desenvolvido anteriormente em C na disciplina 2026-PCAP. Ele permite cadastrar jogadores, jogar contra o computador, consultar o ranking e guardar os dados em um arquivo CSV.

O programa possui os jogos Adivinhe o Número, Cara ou Coroa, UNO simplificado, Pedra, Papel e Tesoura e Par ou Ímpar. Também permite listar, alterar e excluir jogadores.

O ChatGPT foi usado como apoio para adaptar o código para C++, revisar o funcionamento e organizar este README. As decisões e o funcionamento do programa precisam ser compreendidos e explicados pelo estudante.

## 2. Como compilar e executar

Dentro da pasta `fliperama-cpp`, execute:

```bash
g++ -std=c++11 -Wall -Wextra -pedantic -Werror fliperama.cpp -o fliperama
./fliperama
```

A compilação deve terminar sem avisos ou erros. O executável `fliperama` é gerado localmente e não deve ser enviado ao GitHub.

## 3. Arquivos

- `fliperama.cpp`: menu, cadastro, jogos, ranking e funções de leitura e gravação.
- `jogadores.csv`: apelidos e quantidade de partidas de cada jogador, separados por vírgula.
- `README.md`: instruções, comparação entre C e C++ e autoavaliação.
- `.gitignore`: impede que o executável compilado seja enviado ao repositório.

## 4. C x C++: o que mudou

| Operação | Arquivo C: `fliperama.c/fliperama.c` | Arquivo C++: `fliperama.cpp` |
|---|---|---|
| Buscar/comparar apelido | linhas 39–42: função `buscar` com `strcmp` | linhas 74–78: função `buscar` com `==` para comparar strings |
| Cadastrar jogador | linhas 139–164: função `cadastrar`; grava com `strcpy` na linha 160 | linhas 131–148: função `cadastrar`; adiciona com `push_back` nas linhas 144–145 |
| Listar jogadores | linha 167: início de `listar` | linha 151: início de `listar` |
| Excluir jogador | linha 181: início de `excluir` | linha 165: início de `excluir` |
| Salvar CSV | linhas 125–136: função `salvar`, usando `fopen` e `fprintf` | linhas 84–97: função `salvar`, usando `ofstream` |
| Carregar CSV | linha 92: início de `carregar`, usando `fopen` | linha 98: início de `carregar`, usando `ifstream` |
| Ranking | Esta versão em C não possui a função `ranking` | linha 462: início de `ranking` |

Os números indicam onde cada função ou operação aparece nas versões consultadas. Eles podem mudar quando o código for editado.

Na versão C++, os dois vetores precisam manter as mesmas posições para que cada apelido continue associado à quantidade correta de partidas.

## 5. O que o C++ decidiu por mim

Ao adaptar o projeto para C++, algumas escolhas da linguagem mudaram a forma de organizar o programa:

1. **Strings:** usei `string` para guardar e comparar apelidos, em vez de manipular arrays de caracteres com funções como `strcmp` e `strcpy`.
2. **Vetores dinâmicos:** usei dois `vector` paralelos, um para apelidos e outro para partidas. Por isso, cadastro e exclusão precisam alterar os dois na mesma posição.
3. **Referências:** as funções que recebem os vetores por referência podem modificar os dados originais, sem trabalhar apenas com cópias.
4. **Arquivos:** usei `ifstream` para leitura e `ofstream` para gravação do CSV.
5. **Ranking:** a função cria uma lista de índices para ordenar a classificação sem alterar a ordem original dos vetores.

Essas escolhas facilitam algumas tarefas, mas também exigem cuidado para manter os dois vetores sincronizados. O ChatGPT foi utilizado como apoio na adaptação e revisão; preciso conseguir explicar cada uma dessas decisões e demonstrar o funcionamento do programa.

## 6. Autoavaliação

| Critério | Minha reflexão | Onde conferir |
|---|---|---|
| Estrutura, compilação e Git | Preciso verificar a compilação e manter os arquivos-fonte separados dos executáveis. | Seção 2 e histórico do repositório. |
| Cadastro e vetores | O cadastro precisa adicionar apelido e partidas na mesma posição. | Função `cadastrar`, linhas 131 e 144–145. |
| Jogos e operações | O menu reúne os jogos e as operações de cadastro. | Menu e funções de cada jogo. |
| Persistência e ranking | O CSV preserva os dados; o ranking usa índices para não reordenar os cadastros originais. | Funções `salvar`, `carregar` e `ranking`. |
| Documentação | A tabela e as explicações devem ser conferidas com o código atual. | Este README. |

Esta autoavaliação registra o que preciso conferir e explicar; não representa uma nota atribuída pelo professor.

## 7. O que continua comigo da versão em C

A versão em C++ mantém a ideia principal do projeto anterior: cadastrar jogadores, oferecer jogos no terminal e preservar os dados em um arquivo CSV. Também continuam importantes a validação das entradas, a organização do menu e a separação do programa em funções.

A principal mudança foi a forma de representar e manipular os dados. Em C, usei vetores de tamanho definido e funções para trabalhar com strings e arquivos. Em C++, passei a usar `string`, `vector`, referências e os fluxos `ifstream` e `ofstream`. Essa comparação me ajuda a identificar o que foi mantido e o que mudou ao trocar de linguagem.
