# Fliperama do Rafael — versão anterior em Python

Esta pasta guarda materiais de uma versão antiga do Fliperama, desenvolvida em Python para a disciplina PCAP. Ela foi preservada para consulta e histórico; não é a versão atual do projeto em C, C++ ou Java.

## O que esta versão fazia

- Oferecia três jogos: Adivinhe o Número, Pedra-Papel-Tesoura e Par ou Ímpar.
- Mantinha um placar geral e estatísticas por jogador.
- Incluía funções de cadastro e consulta de jogadores.
- Separava os dados de jogadores e placares em arquivos.

## Situação dos arquivos

A documentação foi conferida com os arquivos presentes nesta pasta. Há uma diferença importante em relação à organização esperada de um projeto Python: o arquivo `main.py` atualmente contém código em C, portanto o comando `python3 main.py` não funciona como forma de iniciar esta versão.

Os arquivos de dados identificados no código são:

- `jogadores.py`: usa `jogadores.json` para guardar os cadastros.
- `placar.py`: usa `placar.csv` para o placar geral.
- `placar.py`: também usa `placar_jogadores.csv` para as estatísticas individuais.

## Arquivos de apoio

Os módulos antigos incluem `jogadores.py`, `placar.py`, `telas.py`, `modulos.py`, `adivinhe.py`, `ppt.py` e `parimpar.py`. Eles foram mantidos como material histórico. Como a cópia atual apresenta arquivos que não correspondem totalmente à estrutura Python descrita originalmente, esta pasta deve ser consultada como arquivo histórico, não como uma entrega pronta para execução.

## Etapas de desenvolvimento registradas

- Aula 20 — criação e organização das funções de lógica e validação.
- Aula 21 — desenvolvimento do cadastro de jogadores.
- Aula 22 — cadastro, busca e armazenamento dos jogadores.
- Aula 23 — documentação do projeto e preparação da entrega.

## Limitação conhecida

O armazenamento de jogadores usa JSON, enquanto os placares usam CSV. Essa observação se refere somente a esta versão antiga em Python.
