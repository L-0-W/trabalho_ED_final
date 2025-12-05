import java.util.Random;
import java.util.function.Supplier;

public class Relatorios {

    private static final int[] TAMANHOS = {100, 1000, 10000};

    private long medirMediaNano(int repeticoes, Runnable acao) {
        long total = 0;
        for (int i = 0; i < repeticoes; i++) {
            long ini = System.nanoTime();
            acao.run();
            total += System.nanoTime() - ini;
        }
        return total / repeticoes;
    }

    private String temposInsercaoVetor(String ordem, Supplier<int[]> fornecedor, int repeticoes) {
        StringBuilder sb = new StringBuilder();
        RelatorioVetor rv = new RelatorioVetor();
        for (int tamanho : TAMANHOS) {
            long tempo = medirMediaNano(repeticoes, () -> {
                if ("ordenado".equals(ordem)) {
                    rv.relatorioVetorInsercaoOrdenado(tamanho);
                } else if ("invertido".equals(ordem)) {
                    rv.relatorioVetorInsercaoInvertido(tamanho);
                } else {
                    rv.relatorioVetorInsercaoAleatorio(tamanho);
                }
            });
            sb.append("\nInserção vetor ").append(ordem).append(" (")
              .append(tamanho).append("): ").append(tempo).append("ns");
        }
        return sb.toString();
    }

    private String temposBuscaSequencialVetor(int repeticoes) {
        StringBuilder sb = new StringBuilder();
        RelatorioVetor rv = new RelatorioVetor();
        String[] ordens = {"ordenado", "invertido", "aleatorio"};

        for (String ordem : ordens) {
            for (int tamanho : TAMANHOS) {
                int[] array = switch (ordem) {
                    case "ordenado" -> rv.criarArrayOrdenado(tamanho);
                    case "invertido" -> rv.criarArrayInvertido(tamanho);
                    default -> rv.criarArrayAleatorio(tamanho);
                };

                long primeiro = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaPrimeiro(array));
                long ultimo = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaUltimo(array));
                long meio = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaMeio(array));
                long aleatorios = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaAleatorio(array));
                long inexistente = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaInexistente(array));

                sb.append("\nBusca seq vetor ").append(ordem).append(" (").append(tamanho).append(")")
                  .append(" primeiro: ").append(primeiro).append("ns")
                  .append(" | ultimo: ").append(ultimo).append("ns")
                  .append(" | meio: ").append(meio).append("ns")
                  .append(" | 3 aleatorios: ").append(aleatorios).append("ns")
                  .append(" | inexistente: ").append(inexistente).append("ns");
            }
        }
        return sb.toString();
    }

    private String temposBuscaBinariaVetor(int repeticoes) {
        StringBuilder sb = new StringBuilder();
        RelatorioVetor rv = new RelatorioVetor();

        for (int tamanho : TAMANHOS) {
            int[] array = rv.criarArrayOrdenado(tamanho);
            long primeiro = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaBinariaPrimeiro(array, array[0]));
            long ultimo = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaBinariaUltimo(array, array[array.length - 1]));
            long meio = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaBinariaMeio(array, array[array.length / 2]));
            long aleatorio = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaBinariaAleatorio(array));
            long inexistente = medirMediaNano(repeticoes, () -> rv.relatorioVetorBuscaBinariaInexistente(array, -1));

            sb.append("\nBusca binária vetor ordenado (").append(tamanho).append(")")
              .append(" primeiro: ").append(primeiro).append("ns")
              .append(" | ultimo: ").append(ultimo).append("ns")
              .append(" | meio: ").append(meio).append("ns")
              .append(" | 3 aleatorios: ").append(aleatorio).append("ns")
              .append(" | inexistente: ").append(inexistente).append("ns");
        }
        return sb.toString();
    }

    private String temposOrdenacao(String ordem, boolean merge, int repeticoes) {
        StringBuilder sb = new StringBuilder();
        RelatorioVetor rv = new RelatorioVetor();

        for (int tamanho : TAMANHOS) {
            long tempo = medirMediaNano(repeticoes, () -> {
                int[] arr = switch (ordem) {
                    case "ordenado" -> rv.criarArrayOrdenado(tamanho);
                    case "invertido" -> rv.criarArrayInvertido(tamanho);
                    default -> rv.criarArrayAleatorio(tamanho);
                };
                if (merge) {
                    rv.ordenarMerge(arr, arr.length);
                } else {
                    rv.ordenarBubble(arr);
                }
            });

            sb.append("\n").append(merge ? "Merge" : "Bubble")
              .append(" sort vetor ").append(ordem)
              .append(" (").append(tamanho).append("): ")
              .append(tempo).append("ns");
        }
        return sb.toString();
    }

    private String temposInsercaoAVL(String ordem, int repeticoes) {
        StringBuilder sb = new StringBuilder();
        for (int tamanho : TAMANHOS) {
            long tempo = medirMediaNano(repeticoes, () -> {
                AVL avl = new AVL();
                if ("ordenado".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(i);
                    }
                } else if ("invertido".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(tamanho - i);
                    }
                } else {
                    Random r = new Random();
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(r.nextInt(tamanho + 1));
                    }
                }
            });
            sb.append("\nInserção AVL ").append(ordem).append(" (")
              .append(tamanho).append("): ").append(tempo).append("ns");
        }
        return sb.toString();
    }

    private String temposBuscaAVL(int repeticoes) {
        StringBuilder sb = new StringBuilder();
        String[] ordens = {"ordenado", "invertido", "aleatorio"};
        
        for (String ordem : ordens) {
            for (int tamanho : TAMANHOS) {
                AVL avl = new AVL();
                if ("ordenado".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(i);
                    }
                } else if ("invertido".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(tamanho - i);
                    }
                } else {
                    Random r = new Random();
                    for (int i = 0; i < tamanho; i++) {
                        avl.adicionar(r.nextInt(tamanho + 1));
                    }
                }
                
                long primeiro = medirMediaNano(repeticoes, () -> avl.buscar(0));
                long ultimo = medirMediaNano(repeticoes, () -> avl.buscar(tamanho - 1));
                long meio = medirMediaNano(repeticoes, () -> avl.buscar(tamanho / 2));
                long aleatorio = medirMediaNano(repeticoes, () -> {
                    Random r = new Random();
                    avl.buscar(r.nextInt(tamanho));
                    avl.buscar(r.nextInt(tamanho));
                    avl.buscar(r.nextInt(tamanho));
                });
                long inexistente = medirMediaNano(repeticoes, () -> avl.buscar(-1));

                sb.append("\nBusca AVL ").append(ordem).append(" (").append(tamanho).append(")")
                  .append(" primeiro: ").append(primeiro).append("ns")
                  .append(" | ultimo: ").append(ultimo).append("ns")
                  .append(" | meio: ").append(meio).append("ns")
                  .append(" | 3 aleatorios: ").append(aleatorio).append("ns")
                  .append(" | inexistente: ").append(inexistente).append("ns");
            }
        }
        return sb.toString();
    }

    private String temposInsercaoArvoreB(String ordem, int repeticoes) {
        StringBuilder sb = new StringBuilder();
        for (int tamanho : TAMANHOS) {
            long tempo = medirMediaNano(repeticoes, () -> {
                ArvoreB ab = new ArvoreB();
                if ("ordenado".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(i);
                    }
                } else if ("invertido".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(tamanho - i);
                    }
                } else {
                    Random r = new Random();
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(r.nextInt(tamanho + 1));
                    }
                }
            });
            sb.append("\nInserção ABB ").append(ordem).append(" (")
              .append(tamanho).append("): ").append(tempo).append("ns");
        }
        return sb.toString();
    }

    private String temposBuscaArvoreB(int repeticoes) {
        StringBuilder sb = new StringBuilder();
        String[] ordens = {"ordenado", "invertido", "aleatorio"};
        
        for (String ordem : ordens) {
            for (int tamanho : TAMANHOS) {
                ArvoreB ab = new ArvoreB();
                if ("ordenado".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(i);
                    }
                } else if ("invertido".equals(ordem)) {
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(tamanho - i);
                    }
                } else {
                    Random r = new Random();
                    for (int i = 0; i < tamanho; i++) {
                        ab.inserir(r.nextInt(tamanho + 1));
                    }
                }
                
                long primeiro = medirMediaNano(repeticoes, () -> ab.buscar(0));
                long ultimo = medirMediaNano(repeticoes, () -> ab.buscar(tamanho - 1));
                long meio = medirMediaNano(repeticoes, () -> ab.buscar(tamanho / 2));
                long aleatorio = medirMediaNano(repeticoes, () -> {
                    Random r = new Random();
                    ab.buscar(r.nextInt(tamanho));
                    ab.buscar(r.nextInt(tamanho));
                    ab.buscar(r.nextInt(tamanho));
                });
                long inexistente = medirMediaNano(repeticoes, () -> ab.buscar(-1));

                sb.append("\nBusca ABB ").append(ordem).append(" (").append(tamanho).append(")")
                  .append(" primeiro: ").append(primeiro).append("ns")
                  .append(" | ultimo: ").append(ultimo).append("ns")
                  .append(" | meio: ").append(meio).append("ns")
                  .append(" | 3 aleatorios: ").append(aleatorio).append("ns")
                  .append(" | inexistente: ").append(inexistente).append("ns");
            }
        }
        return sb.toString();
    }

    public String fazerRelatoriosCompletos(int repeticoes) {
        StringBuilder sb = new StringBuilder();

        sb.append("--- Inserção Vetor ---");
        sb.append(temposInsercaoVetor("ordenado", null, repeticoes));
        sb.append(temposInsercaoVetor("invertido", null, repeticoes));
        sb.append(temposInsercaoVetor("aleatorio", null, repeticoes));

        sb.append("\n--- Busca Sequencial Vetor ---");
        sb.append(temposBuscaSequencialVetor(repeticoes));

        sb.append("\n--- Busca Binária Vetor (apenas ordenado) ---");
        sb.append(temposBuscaBinariaVetor(repeticoes));

        sb.append("\n--- Ordenação Bubble ---");
        sb.append(temposOrdenacao("ordenado", false, repeticoes));
        sb.append(temposOrdenacao("aleatorio", false, repeticoes));
        sb.append(temposOrdenacao("invertido", false, repeticoes));

        sb.append("\n--- Ordenação Merge ---");
        sb.append(temposOrdenacao("ordenado", true, repeticoes));
        sb.append(temposOrdenacao("aleatorio", true, repeticoes));
        sb.append(temposOrdenacao("invertido", true, repeticoes));

        sb.append("\n--- Inserção AVL ---");
        sb.append(temposInsercaoAVL("ordenado", repeticoes));
        sb.append(temposInsercaoAVL("aleatorio", repeticoes));
        sb.append(temposInsercaoAVL("invertido", repeticoes));

        sb.append("\n--- Busca AVL ---");
        sb.append(temposBuscaAVL(repeticoes));

        sb.append("\n--- Inserção ABB (ArvoreB.java) ---");
        sb.append(temposInsercaoArvoreB("ordenado", repeticoes));
        sb.append(temposInsercaoArvoreB("aleatorio", repeticoes));
        sb.append(temposInsercaoArvoreB("invertido", repeticoes));

        sb.append("\n--- Busca ABB (ArvoreB.java) ---");
        sb.append(temposBuscaArvoreB(repeticoes));

        return sb.toString();
    }
}
