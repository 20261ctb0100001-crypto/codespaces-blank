# Fliperama em Java — MeuApp v5.0

## 1. Sobre o projeto

Este é o Fliperama desenvolvido em Java na disciplina 2026-PCAP, como continuação dos exercícios da Aula 33. O programa apresenta um menu no terminal, permite cadastrar e listar jogadores e oferece o jogo **Adivinhe o Número**.

Cada jogador possui um apelido e um contador de partidas. Ao concluir uma partida do jogo, o contador do jogador é atualizado.

## 2. Como compilar e executar

É necessário ter o JDK instalado. Dentro desta pasta, execute:

```bash
javac *.java
java Fliperama
```

O comando `javac` gera arquivos `.class` localmente. Eles não devem ser enviados ao GitHub.

## 3. Arquivos do projeto

- `Fliperama.java`: método principal, menu, cadastro, listagem, busca, validação de entradas e jogo Adivinhe.
- `Jogador.java`: classe que representa cada jogador, com os atributos `apelido` e `partidas`.
- `.gitignore`: ignora os arquivos compilados `.class`.
- `README.md`: documentação e instruções de execução.

## 4. Funcionalidades

1. **Adivinhe o Número:** sorteia um número de 1 a 100, recebe palpites e informa se o número sorteado é maior ou menor. O jogador precisa estar cadastrado.
2. **Cadastrar jogador:** registra um apelido e inicia sua quantidade de partidas em zero. Não permite apelido vazio ou repetido.
3. **Listar jogadores:** mostra os jogadores cadastrados, suas partidas e o total de jogadores usando `size()`.
4. **Sair:** encerra o programa.

A busca compara os apelidos com `equals()`. As entradas numéricas são verificadas para evitar opções fora do intervalo.

## 5. Organização dos dados

Os jogadores ficam em um `ArrayList<Jogador>`. Os dados permanecem na memória enquanto o programa está em execução; ao fechar o programa, os cadastros são reiniciados. Esta versão não grava os jogadores em arquivo.

## 6. Uso de ferramentas de apoio

O ChatGPT foi utilizado como apoio para revisar a organização do código e preparar a documentação. O código deve ser estudado, compreendido e validado pelo estudante, que é responsável pela entrega.
