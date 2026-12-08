# Fliperama em Java — MeuApp v5.0

## 1. Sobre o projeto

Este projeto de terminal foi desenvolvido para a disciplina 2026-PCAP. Ele reúne cadastro de jogadores, jogos contra o computador, registro de partidas, alteração e exclusão de cadastros e ranking.

**Autor do projeto:** Rafael Glinski de Oliveira.

## 2. Como compilar e executar

É necessário ter o JDK instalado, com os comandos \`java\` e \`javac\` disponíveis.

Na raiz do repositório:

\`\`\`bash
bash fliperama-java/executar.sh
\`\`\`

Dentro da pasta \`fliperama-java\`:

\`\`\`bash
bash executar.sh
\`\`\`

O script compila os arquivos Java, inicia o programa e remove os arquivos \`.class\` ao terminar.

## 3. Arquivos e funcionalidades

- \`Fliperama.java\`: menu, cadastro, consulta, alteração, exclusão, jogos, ranking e salvamento.
- \`Jogador.java\`: classe que representa cada jogador e registra partidas ou troca o apelido.
- \`executar.sh\`: compila e executa o programa.
- \`jogadores.csv\`: guarda os apelidos e a quantidade de partidas.
- \`.gitignore\`: ignora arquivos \`.class\` gerados pela compilação.

O menu oferece Adivinhe o Número, Cara ou Coroa, UNO simplificado, Pedra-Papel-Tesoura e Par ou Ímpar. Também permite cadastrar, listar, excluir e alterar jogadores, além de consultar o ranking.

## 4. Comparação entre C++ e Java

A tabela compara as versões atuais dos arquivos deste repositório. Os números indicam as linhas em que cada operação começa ou aparece e podem mudar quando o código for editado.

| Operação | C++: \`fliperama.cpp\` | Java: \`Fliperama.java\` |
|---|---:|---:|
| Buscar apelido | linha 74: função \`buscar\`; comparação de \`string\` na linha 76 | linha 58: função \`buscar\`; comparação com \`equals()\` na linha 60 |
| Cadastrar jogador | linha 131: função \`cadastrar\`; adiciona nos dois vetores nas linhas 144–145 | linha 114: função \`cadastrar\`; adiciona um objeto na lista na linha 126 |
| Excluir jogador | linha 165: função \`excluir\`; remove dos dois vetores nas linhas 187–188 | linha 142: função \`excluir\`; remove da lista na linha 157 |
| Salvar e carregar CSV | linha 84: função \`salvar\`; linha 99: função \`carregar\` | linha 75: função \`salvar\`; linha 86: função \`carregar\` |
| Registrar uma partida | o contador é atualizado no vetor \`partidas\` dentro das funções dos jogos | linha 182: função \`registrarPartida\`; a classe \`Jogador\` incrementa o contador no método \`registrarPartida()\` |
| Ranking | linha 462: função \`ranking\`; cria uma ordem de índices a partir da linha 463 | linha 341: função \`ranking\`; copia a lista na linha 347 e ordena a cópia na linha 348 |

Em C++, os apelidos e as quantidades de partidas ficam em dois vetores paralelos. Em Java, cada objeto \`Jogador\` reúne o apelido e a quantidade de partidas, e os objetos ficam em um \`ArrayList\`.

## 5. Decisões da versão em Java

Uma decisão importante foi representar cada cadastro com um objeto da classe \`Jogador\`. Assim, o apelido e a quantidade de partidas ficam juntos, em vez de depender de duas listas separadas.

Também usei \`ArrayList\` porque a quantidade de jogadores pode aumentar ou diminuir durante a execução. Para procurar um apelido, o programa usa \`equals()\`, que compara o conteúdo dos textos. No ranking, uma cópia da lista é ordenada, preservando a ordem original do cadastro.

O arquivo \`jogadores.csv\` guarda os dados entre execuções. O programa carrega os registros ao iniciar e salva as alterações durante o uso.

## 6. Autoavaliação e ferramentas de apoio

Com este projeto, pratiquei classes e objetos, listas dinâmicas, métodos, validação de entradas, leitura e gravação de arquivos e organização de dados. A comparação com C++ ajudou a perceber a diferença entre manter dados em vetores paralelos e reuni-los em objetos.

Ainda preciso praticar mais os testes de cada jogo e explicar com minhas palavras as decisões do código. O ChatGPT foi utilizado como apoio para revisar trechos, esclarecer dúvidas e organizar a documentação. As sugestões precisam ser compreendidas e conferidas por mim; este registro não substitui a explicação individual do funcionamento do programa.