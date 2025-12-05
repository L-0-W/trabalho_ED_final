# Análise de Desempenho de Estruturas de Dados em Java

Este projeto tem como objetivo analisar o desempenho de diferentes estruturas de dados e algoritmos em Java, comparando tempos de execução para operações de inserção, busca e ordenação.

## Estrutura do Projeto

O projeto é composto pelos seguintes arquivos:

*   **Main.java**: Classe principal que executa os testes e imprime os relatórios no console.
*   **Relatorios.java**: Classe responsável por orquestrar os testes, executando-os múltiplas vezes e calculando a média dos tempos.
*   **RelatorioVetor.java**: Implementação dos testes para vetores (arrays), incluindo inserção, busca linear, busca binária e algoritmos de ordenação (Bubble Sort e Merge Sort).
*   **RelatorioAVL.java**: Implementação dos testes para Árvore AVL.
*   **RelatorioArvoreB.java**: Implementação dos testes para Árvore B.
*   **AVL.java**: Implementação da estrutura de dados Árvore AVL.
*   **ArvoreB.java**: Implementação da estrutura de dados Árvore B.
*   **No.java**: Classe auxiliar representando um nó da Árvore AVL.
*   **NoB.java**: Classe auxiliar representando um nó da Árvore B.

## Como Compilar e Executar

Para compilar e executar o projeto, certifique-se de ter o JDK (Java Development Kit) instalado e configurado no seu sistema.

1.  Abra o terminal (cmd ou PowerShell) na pasta do projeto.
2.  Compile todos os arquivos `.java`:
    ```bash
    javac *.java
    ```
3.  Execute a classe principal:
    ```bash
    java Main
    ```

## Saída

A execução do programa gerará um relatório no console com os tempos médios (em nanosegundos) para cada operação testada. Recomenda-se redirecionar a saída para um arquivo de texto para facilitar a análise:

```bash
java Main > resultados.txt
```
