# Fliperama em C++ — MeuApp v4.0

## 1. Sobre o projeto

Este é o Fliperama que comecei a fazer em C e depois adaptei para C++. Ele funciona pelo terminal e reúne alguns jogos, além das opções para cadastrar, listar, alterar e excluir jogadores.

Os jogos disponíveis são Adivinhe o Número, Cara ou Coroa, UNO simplificado, Pedra, Papel e Tesoura e Par ou Ímpar. O programa também guarda a quantidade de partidas de cada jogador e mostra um ranking.

Usei o ChatGPT como apoio para tirar dúvidas, revisar partes do código e organizar este README. Mesmo com essa ajuda, preciso entender o que cada parte faz e conseguir explicar o funcionamento do programa.

## 2. Como executar

Entre na pasta \`fliperama-cpp\` e compile com:

\`\`\`bash
g++ -std=c++11 -Wall -Wextra -pedantic -Werror fliperama.cpp -o fliperama
\`\`\`

Depois, execute:

\`\`\`bash
./fliperama
\`\`\`

O menu vai aparecer no terminal. O executável é criado no computador e não precisa ser enviado ao GitHub.

## 3. Arquivos do projeto

- \`fliperama.cpp\`: contém o menu, os jogos e as funções para cuidar dos jogadores.
- \`jogadores.csv\`: guarda os apelidos e a quantidade de partidas.
- \`README.md\`: explica o projeto e como executá-lo.
- \`.gitignore\`: evita que o executável compilado seja enviado ao GitHub.

## 4. O que mudou do C para o C++?

Como eu já tinha feito uma versão em C, aproveitei a ideia e algumas partes da organização. Mas precisei mudar a maneira de trabalhar com textos, listas e arquivos.

| Parte do programa | Em C | Em C++ |
|---|---|---|
| Comparar apelidos | \`strcmp\` | \`==\` com \`string\` |
| Guardar apelidos | Vetor de caracteres | \`vector<string>\` |
| Adicionar jogadores | Manipulação manual do vetor | \`push_back\` |
| Salvar dados | \`fopen\` e \`fprintf\` | \`ofstream\` |
| Ler dados | \`fopen\` e leitura com funções de C | \`ifstream\` |
| Ranking | Não existia nesta versão | Função \`ranking\` |

Algumas funções também podem ser encontradas nestas linhas:

| Função | C | C++ |
|---|---:|---:|
| Buscar jogador | 39 | 74 |
| Carregar dados | 92 | 99 |
| Salvar dados | 125 | 84 |
| Cadastrar jogador | 139 | 131 |
| Adicionar apelido | 160 (\`strcpy\`) | 144 (\`push_back\`) |
| Listar jogadores | 167 | 151 |
| Excluir jogador | 181 | 165 |
| Ranking | Não tinha | 462 |

Os números indicam onde as funções ou operações aparecem nos arquivos atuais. Eles podem mudar se o código for editado.

## 5. O que achei mais interessante

Uma das coisas que achei interessante foi usar \`string\` para trabalhar com os apelidos. No C, eu precisava lidar diretamente com arrays de caracteres; no C++, essa parte ficou mais simples.

Também usei \`vector\`, que facilita adicionar e remover jogadores. No meu código, os apelidos e as partidas ficam em dois vetores separados, então preciso manter as posições deles alinhadas.

Outra parte foi salvar e carregar os dados usando \`ofstream\` e \`ifstream\`. Assim, os jogadores continuam registrados quando o programa é fechado e aberto novamente.

O ranking também foi uma novidade nessa versão. Ele organiza a classificação usando os índices dos jogadores, sem mudar a ordem original dos vetores.

## 6. Minha avaliação

Acho que consegui avançar bastante ao passar o projeto de C para C++. Pratiquei listas, textos, arquivos, funções e a organização do programa.

Ainda tenho coisas para aprender, principalmente testar melhor todas as opções e explicar cada parte do código sem depender da documentação. Esta tabela é minha forma de conferir o que já implementei e o que preciso continuar estudando.

| Parte | O que consegui fazer |
|---|---|
| Cadastro | Criar, listar, alterar e excluir jogadores. |
| Jogos | Reunir cinco jogos no menu. |
| Salvamento | Guardar os dados dos jogadores em CSV. |
| Ranking | Mostrar os jogadores de acordo com as partidas. |
| Aprendizado | Conhecer recursos do C++ e comparar com o que usei em C. |

## 7. Conclusão

Gostei de continuar o projeto em C++, porque pude aproveitar a ideia da versão em C e aprender outras maneiras de fazer as mesmas tarefas.

Algumas partes deram mais trabalho na hora de adaptar, mas fui entendendo melhor como usar \`string\`, \`vector\` e os arquivos. Sei que ainda preciso praticar, mas esse projeto me ajudou a conhecer melhor a linguagem e a organizar um programa maior.