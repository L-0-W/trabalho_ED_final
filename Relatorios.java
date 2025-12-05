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
}
