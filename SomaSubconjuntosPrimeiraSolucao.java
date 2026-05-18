import java.util.ArrayList;
import java.util.List;

public class SomaSubconjuntosPrimeiraSolucao {

    private int[] numeros;
    private int alvo;
    private List<Integer> subconjunto;
    private Metricas metricas;

    public void resolver(int[] numeros, int alvo) {
        this.numeros = numeros;
        this.alvo = alvo;
        this.subconjunto = new ArrayList<>();
        this.metricas = new Metricas();

        metricas.iniciar();

        boolean encontrou = buscar(0, 0);

        metricas.finalizar();

        if (encontrou) {
            System.out.println();
            System.out.println("Primeira solução encontrada:");
            imprimirSubconjunto();
        } else {
            System.out.println();
            System.out.println("Nenhuma solução encontrada.");
        }

        metricas.imprimir();
    }

    private boolean buscar(int indice, int somaAtual) {
        metricas.incrementarChamadasRecursivas();
        metricas.incrementarIteracoes();

        if (somaAtual == alvo) {
            metricas.incrementarSolucoesEncontradas();
            return true;
        }

        if (indice == numeros.length) {
            return false;
        }

        subconjunto.add(numeros[indice]);

        if (buscar(indice + 1, somaAtual + numeros[indice])) {
            return true;
        }

        subconjunto.remove(subconjunto.size() - 1);

        if (buscar(indice + 1, somaAtual)) {
            return true;
        }

        return false;
    }

    private void imprimirSubconjunto() {
        System.out.println(subconjunto);
    }
}