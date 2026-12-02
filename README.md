# 🎮 Gerenciador e Analisador Estatístico de Jogadores

Sistema de console desenvolvido em **Java** para cadastro massivo, consulta e análise estatística de desempenho de jogadores. A aplicação utiliza **arrays paralelos** e **modularização em métodos** para processar entre **1.000 e 5.000 registros** gerados dinamicamente.

## 📋 Funcionalidades do Sistema

Ao iniciar, o sistema valida a quantidade de jogadores desejada (entre 1.000 e 5.000) e gera automaticamente uma base de dados coerente (garantindo, por exemplo, que o número de vitórias nunca ultrapasse o total de partidas jogadas). Em seguida, disponibiliza um menu interativo:

1. **Listar Todos os Jogadores:** Exibe a ficha completa (nome, idade, pontuação, partidas e vitórias) de toda a base cadastrada.
2. **Melhor(es) Jogador(es):** Identifica a maior pontuação da base e exibe todos os jogadores empatados no topo do ranking.
3. **Pior(es) Jogador(es):** Identifica a menor pontuação registrada e lista os respectivos jogadores.
4. **Média Geral de Pontuação:** Calcula e exibe a média aritmética de pontos de todos os participantes.
5. **Jogadores Acima da Média:** Filtra e contabiliza todos os jogadores que superaram a média geral da base.
6. **Estatísticas Gerais:** Gera um painel analítico contendo:
   * Maior e menor idade cadastrada
   * Média de idade dos jogadores
   * Somatório total de vitórias e derrotas da base
   * Percentual de jogadores de elite (pontuação acima de **7.000 pontos**)
7. **Busca por Nome:** Realiza pesquisa linear *case-insensitive* (ignorando maiúsculas/minúsculas) para localizar um jogador específico.

## 💻 Exemplo de Saída (Estatísticas)

```text
========== ESTATÍSTICAS GERAIS ==========
Maior idade...........................: 69 anos
Menor idade...........................: 12 anos
Média de idade........................: 40.4 anos
Total de vitórias.....................: 18420
Total de derrotas.....................: 18915
Jogadores com mais de 7.000 pontos....: 29.85%
=========================================
```

## 🛠️ Tecnologias e Conceitos Aplicados
* **Java (JDK 17+)**
* **Estruturas de Dados:** Manipulação sincronizada de múltiplos arrays unidimensionais paralelos.
* **Modularização:** Divisão de responsabilidades em métodos estáticos coesos e reutilizáveis.
* **Tratamento de Exceções:** Validação segura de entradas numéricas com `try/catch` (`NumberFormatException`).
* **Geração de Dados:** Uso da classe `java.util.Random` com regras de domínio aplicadas.

## 🚀 Como Executar

1. Baixe ou clone este repositório (`https://github.com`).
2. Abra o terminal na pasta do projeto e compile o arquivo: `javac GerenciadorEstatisticasJogadores.java`
3. Execute o programa: `java GerenciadorEstatisticasJogadores`
