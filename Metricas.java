public class Metricas {

    private long inicio;
    private long fim;

    private long chamadasRecursivas;
    private long iteracoes;
    private long solucoesEncontradas;

    public void iniciar() {
        inicio = System.nanoTime();
    }

    public void finalizar() {
        fim = System.nanoTime();
    }

    public void incrementarChamadasRecursivas() {
        chamadasRecursivas++;
    }

    public void incrementarIteracoes() {
        iteracoes++;
    }

    public void incrementarSolucoesEncontradas() {
        solucoesEncontradas++;
    }

    public void imprimir() {
        double tempoSegundos = (fim - inicio) / 1_000_000_000.0;

        System.out.println();
        System.out.println("------------- MÉTRICAS -------------");
        System.out.printf("Tempo de execução: %.6f segundos%n", tempoSegundos);
        System.out.println("Chamadas recursivas: " + chamadasRecursivas);
        System.out.println("Iterações/verificações: " + iteracoes);
        System.out.println("Soluções encontradas: " + solucoesEncontradas);
        System.out.println("------------------------------------");
    }
}