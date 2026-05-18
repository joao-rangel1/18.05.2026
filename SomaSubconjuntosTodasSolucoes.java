import java.util.ArrayList;
import java.util.List;

public class SomaSubconjuntosTodasSolucoes {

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

        buscar(0, 0);

        metricas.finalizar();

        metricas.imprimir();
    }

    private void buscar(int indice, int somaAtual) {
        metricas.incrementarChamadasRecursivas();
        metricas.incrementarIteracoes();

        if (somaAtual == alvo) {
            metricas.incrementarSolucoesEncontradas();

            System.out.println();
            System.out.println("Solução:");
            imprimirSubconjunto();

            return;
        }

        if (indice == numeros.length) {
            return;
        }

        subconjunto.add(numeros[indice]);

        buscar(indice + 1, somaAtual + numeros[indice]);

        subconjunto.remove(subconjunto.size() - 1);

        buscar(indice + 1, somaAtual);
    }

    private void imprimirSubconjunto() {
        System.out.println(subconjunto);
    }
}