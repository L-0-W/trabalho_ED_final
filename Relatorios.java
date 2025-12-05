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
}
