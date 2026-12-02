# Fliperama em Java — MeuApp v5.0

## Sobre

Projeto de terminal da disciplina 2026-PCAP. O programa permite cadastrar jogadores, jogar, acompanhar partidas, alterar cadastros e consultar o ranking.

**Autor do projeto:** Rafael Glinski de Oliveira

## Requisitos

- Java JDK instalado.
- Comandos `java` e `javac` disponíveis no terminal.

O projeto usa somente a biblioteca padrão do Java.

## Como executar

Na raiz do repositório:

```bash
bash fliperama-java/executar.sh
```

Dentro da pasta `fliperama-java`:

```bash
bash executar.sh
```

O script compila os arquivos, inicia o programa e remove os arquivos `.class` ao encerrar.

## Arquivos

- `Fliperama.java`: menu, jogos, cadastro, consulta, alteração, exclusão, ranking e persistência.
- `Jogador.java`: dados e operações básicas de cada jogador.
- `executar.sh`: compilação e execução.
- `.gitignore` (na raiz do repositório): ignora arquivos gerados e dados locais.
- `README.md`: documentação.

## Menu

| Opção | Função |
|---|---|
| 1 | Adivinhe o Número |
| 2 | Cadastrar jogador |
| 3 | Listar jogadores |
| 4 | Excluir jogador |
| 5 | Cara ou Coroa |
| 6 | UNO simplificado |
| 7 | Pedra, Papel e Tesoura |
| 8 | Alterar apelido |
| 9 | Par ou Ímpar |
| 10 | Ranking |
| 0 | Salvar e sair |

É necessário cadastrar um jogador antes de iniciar uma partida.

## Organização dos dados

A lista de jogadores utiliza `ArrayList<Jogador>`. Cada jogador possui um apelido e a quantidade de partidas registradas. A classe `Jogador` oferece operações para registrar uma partida e trocar o apelido.

A busca de apelidos utiliza `equals()`, que compara o conteúdo dos textos. O método `size()` informa quantos jogadores estão cadastrados. O ranking organiza uma cópia da lista pela quantidade de partidas, sem mudar a ordem original dos cadastros.

## Salvamento

Os dados ficam no arquivo local `jogadores.csv`. O programa carrega os registros ao iniciar e salva as alterações durante a execução. Cada linha contém o apelido e o total de partidas, separados por vírgula.

Exemplo:

```csv
Rafael,3
```

O arquivo é criado na pasta de execução e não precisa ser enviado ao repositório.

## Apoio no desenvolvimento

Ferramentas de apoio, incluindo inteligência artificial, foram utilizadas na revisão e reorganização do projeto.
