import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println();
            System.out.println("====================================");
            System.out.println(" MENU - BACKTRACKING");
            System.out.println("====================================");
            System.out.println("1 - N-Rainhas: primeira solução");
            System.out.println("2 - N-Rainhas: todas as soluções");
            System.out.println("3 - Soma dos subconjuntos: primeira solução");
            System.out.println("4 - Soma dos subconjuntos: todas as soluções");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    executarNRainhasPrimeiraSolucao(scanner);
                    break;

                case 2:
                    executarNRainhasTodasSolucoes(scanner);
                    break;

                case 3:
                    executarSomaSubconjuntosPrimeiraSolucao(scanner);
                    break;

                case 4:
                    executarSomaSubconjuntosTodasSolucoes(scanner);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void executarNRainhasPrimeiraSolucao(Scanner scanner) {
        System.out.print("Informe o valor de N: ");
        int n = scanner.nextInt();

        NRainhasPrimeiraSolucao algoritmo = new NRainhasPrimeiraSolucao();
        algoritmo.resolver(n);
    }

    private static void executarNRainhasTodasSolucoes(Scanner scanner) {
        System.out.print("Informe o valor de N: ");
        int n = scanner.nextInt();

        NRainhasTodasSolucoes algoritmo = new NRainhasTodasSolucoes();
        algoritmo.resolver(n);
    }

    private static void executarSomaSubconjuntosPrimeiraSolucao(Scanner scanner) {
        System.out.print("Informe a quantidade de números: ");
        int tamanho = scanner.nextInt();

        int[] numeros = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("Informe a soma alvo: ");
        int alvo = scanner.nextInt();

        SomaSubconjuntosPrimeiraSolucao algoritmo = new SomaSubconjuntosPrimeiraSolucao();
        algoritmo.resolver(numeros, alvo);
    }

    private static void executarSomaSubconjuntosTodasSolucoes(Scanner scanner) {
        System.out.print("Informe a quantidade de números: ");
        int tamanho = scanner.nextInt();

        int[] numeros = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("Informe a soma alvo: ");
        int alvo = scanner.nextInt();

        SomaSubconjuntosTodasSolucoes algoritmo = new SomaSubconjuntosTodasSolucoes();
        algoritmo.resolver(numeros, alvo);
    }
}