# Documentação do repositório

Este repositório reúne exercícios de programação, as versões do projeto Fliperama em C, C++ e Java e materiais históricos do curso técnico de Tecnologia da Informação.

## Organização principal

- `beecrowd/C/`: exercícios resolvidos em C.
- `beecrowd/C++/`: exercícios resolvidos em C++.
- `beecrowd/Python/`: exercícios resolvidos em Python.
- `fliperama.c/`: versão atual do Fliperama em C, com código-fonte, dados e versões anteriores.
- `fliperama-cpp/`: versão do Fliperama em C++.
- `fliperama-java/`: versão do Fliperama em Java.
- `historico/`: materiais de aulas, estudos, dados antigos e documentação complementar.
- `.github/workflows/`: automações de validação do projeto.

## Fliperama em C

O **Fliperama em C** é um programa de terminal com cadastro de jogadores e jogos simples. O código principal está em `fliperama.c/fliperama.c` e os dados dos jogadores ficam em `fliperama.c/jogadores.csv`.

Para executar no GitHub Codespaces ou Linux:

```bash
cd /workspaces/codespaces-blank/fliperama.c
gcc -std=c99 -Wall -Wextra -pedantic -Werror fliperama.c -o fliperama
./fliperama
```

Consulte `fliperama.c/README.md` para as instruções e funcionalidades detalhadas da versão em C.

## Fliperama em C++

O código da versão em C++ está em `fliperama-cpp/fliperama.cpp`. Entre na pasta `fliperama-cpp/` e siga as instruções de `fliperama-cpp/README.md` para compilar e executar.

## Fliperama em Java

O código da versão em Java está em `fliperama-java/Fliperama.java`, acompanhado da classe `Jogador.java` e do script `executar.sh`. Consulte `fliperama-java/README.md` para executar o programa.

## Exercícios Beecrowd

Os exercícios estão separados por linguagem dentro da pasta `beecrowd/`. Cada arquivo pode ser compilado ou executado individualmente, conforme a linguagem utilizada.

## Histórico

A pasta `historico/` preserva materiais de estudo e versões antigas. Ela não substitui nem duplica as pastas atuais de exercícios e do Fliperama.

## Autor e ferramentas de apoio

Repositório desenvolvido no contexto das atividades do curso técnico de Tecnologia da Informação. O ChatGPT foi utilizado como apoio para revisão e documentação; o conteúdo deve ser compreendido e conferido pelo autor.
