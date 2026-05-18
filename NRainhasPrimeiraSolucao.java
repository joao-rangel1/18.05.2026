public class NRainhasPrimeiraSolucao {

    private int n;
    private int[] tabuleiro;
    private Metricas metricas;

    public void resolver(int n) {
        this.n = n;
        this.tabuleiro = new int[n];
        this.metricas = new Metricas();

        for (int i = 0; i < n; i++) {
            tabuleiro[i] = -1;
        }

        metricas.iniciar();

        boolean encontrou = resolverColuna(0);

        metricas.finalizar();

        if (encontrou) {
            System.out.println();
            System.out.println("Primeira solução encontrada:");
            imprimirTabuleiro();
        } else {
            System.out.println();
            System.out.println("Nenhuma solução encontrada.");
        }

        metricas.imprimir();
    }

    private boolean resolverColuna(int coluna) {
        metricas.incrementarChamadasRecursivas();

        if (coluna == n) {
            metricas.incrementarSolucoesEncontradas();
            return true;
        }

        for (int linha = 0; linha < n; linha++) {
            metricas.incrementarIteracoes();

            if (posicaoSegura(linha, coluna)) {
                tabuleiro[coluna] = linha;

                if (resolverColuna(coluna + 1)) {
                    return true;
                }

                tabuleiro[coluna] = -1;
            }
        }

        return false;
    }

    private boolean posicaoSegura(int linha, int coluna) {
        for (int colunaAnterior = 0; colunaAnterior < coluna; colunaAnterior++) {
            int linhaAnterior = tabuleiro[colunaAnterior];

            boolean mesmaLinha = linhaAnterior == linha;
            boolean mesmaDiagonal = Math.abs(linhaAnterior - linha) == Math.abs(colunaAnterior - coluna);

            if (mesmaLinha || mesmaDiagonal) {
                return false;
            }
        }

        return true;
    }

    private void imprimirTabuleiro() {
        for (int linha = 0; linha < n; linha++) {
            for (int coluna = 0; coluna < n; coluna++) {
                if (tabuleiro[coluna] == linha) {
                    System.out.print(" Q ");
                } else {
                    System.out.print(" . ");
                }
            }

            System.out.println();
        }
    }
}