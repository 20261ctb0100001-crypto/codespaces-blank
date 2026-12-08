# Fliperama do Rafael — versão anterior em Python

Esta é uma versão antiga do Fliperama, desenvolvida em Python para a disciplina PCAP, no 1º ano do Técnico em Informática do IFPR. Ela foi preservada para consulta e histórico; não é a versão atual do projeto em C, C++ ou Java.

## O que esta versão faz

- Oferece três jogos pelo menu: Adivinhe o Número, Pedra-Papel-Tesoura e Par ou Ímpar.
- Mantém um placar com a quantidade de vezes que cada jogo foi jogado.
- Permite cadastrar, listar, alterar e excluir jogadores.
- Guarda os dados em arquivos CSV para reutilizá-los ao iniciar o programa novamente.

## Como executar

A partir desta pasta, abra o terminal e execute:

```bash
python3 main.py
```

## Arquivos

- `main.py` — controla o menu principal, o placar e as chamadas dos jogos.
- `telas.py` — ferramentas visuais do programa.
- `modulos.py` — lógica e validação de entradas.
- `placar.py` — funções relacionadas aos dados do placar.
- `jogadores.py` — funções de dados e cadastro dos jogadores.
- `adivinhe.py` — jogo Adivinhe o Número.
- `ppt.py` — jogo Pedra-Papel-Tesoura.
- `parimpar.py` — jogo Par ou Ímpar.
- `placar.csv` — arquivo que guarda os dados do placar.
- `jogadores.csv` — arquivo que guarda os dados dos jogadores.

## Etapas de desenvolvimento registradas

- Aula 20 — criação e organização das funções de lógica e validação.
- Aula 21 — desenvolvimento do cadastro de jogadores.
- Aula 22 — cadastro, busca e armazenamento dos jogadores.
- Aula 23 — documentação do projeto e preparação da entrega.

## Limitação conhecida nesta versão

O uso de vírgulas em nomes de jogadores pode causar problemas no armazenamento em CSV. Esta observação se refere somente a esta versão antiga em Python.
