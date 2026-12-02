import java.util.Random;
import java.util.Scanner;

public class GerenciadorEstatisticasJogadores {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        int qtd;
        do {
            System.out.print("Quantidade de jogadores a cadastrar (1000 a 5000): ");
            qtd = lerInteiro();
            if (qtd < 1000 || qtd > 5000) {
                System.out.println("Valor inválido! Informe um número entre 1000 e 5000.");
            }
        } while (qtd < 1000 || qtd > 5000);

        String[] nomes = new String[qtd];
        int[] idades = new int[qtd];
        int[] pontuacoes = new int[qtd];
        int[] qtdPartidas = new int[qtd];
        int[] qtdVitorias = new int[qtd];

        cadastrar(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
        System.out.println(qtd + " jogadores cadastrados com sucesso!");

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    listar(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 2:
                    exibirMelhorJogador(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 3:
                    exibirPiorJogador(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 4:
                    System.out.printf("Média de Pontuação: %.2f%n", calcularMedia(pontuacoes));
                    break;
                case 5:
                    exibirJogadoresAcimaDaMedia(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 6:
                    exibirEstatisticas(idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 7:
                    buscarPorNome(nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                    break;
                case 8:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Escolha um número de 1 a 8.");
            }
        } while (opcao != 8);

        sc.close();
    }

    static int lerInteiro() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void mostrarMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1 - Listar todos os jogadores");
        System.out.println("2 - Melhor jogador (maior pontuação)");
        System.out.println("3 - Pior jogador (menor pontuação)");
        System.out.println("4 - Média geral de pontuação");
        System.out.println("5 - Jogadores acima da média");
        System.out.println("6 - Estatísticas gerais");
        System.out.println("7 - Buscar jogador pelo nome");
        System.out.println("8 - Encerrar");
        System.out.print("Escolha uma opção: ");
    }

    static void exibirJogador(int i, String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        System.out.println("----------------------------------");
        System.out.println("Nome: " + nomes[i]);
        System.out.println("Idade: " + idades[i] + " anos");
        System.out.println("Pontuação: " + pontuacoes[i]);
        System.out.println("Partidas jogadas: " + qtdPartidas[i]);
        System.out.println("Vitórias: " + qtdVitorias[i]);
    }

    static void cadastrar(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        for (int i = 0; i < nomes.length; i++) {
            nomes[i] = "Jogador " + (i + 1);
            idades[i] = random.nextInt(58) + 12;
            pontuacoes[i] = random.nextInt(10000) + 1;
            qtdPartidas[i] = random.nextInt(31);
            qtdVitorias[i] = random.nextInt(qtdPartidas[i] + 1);
        }
        System.out.println("\nBase de dados gerada automaticamente!");
    }

    static void listar(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        for (int i = 0; i < nomes.length; i++) {
            exibirJogador(i, nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
        }
    }

    static void exibirMelhorJogador(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        int maior = pontuacoes[0];
        for (int i = 1; i < pontuacoes.length; i++) {
            if (pontuacoes[i] > maior) {
                maior = pontuacoes[i];
            }
        }
        System.out.println("\n==== MELHOR(ES) JOGADOR(ES) ====");
        for (int i = 0; i < pontuacoes.length; i++) {
            if (pontuacoes[i] == maior) {
                exibirJogador(i, nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
            }
        }
    }

    static void exibirPiorJogador(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        int menor = pontuacoes[0];
        for (int i = 1; i < pontuacoes.length; i++) {
            if (pontuacoes[i] < menor) {
                menor = pontuacoes[i];
            }
        }
        System.out.println("\n==== PIOR(ES) JOGADOR(ES) ====");
        for (int i = 0; i < pontuacoes.length; i++) {
            if (pontuacoes[i] == menor) {
                exibirJogador(i, nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
            }
        }
    }

    static double calcularMedia(int[] valores) {
        long soma = 0;
        for (int i = 0; i < valores.length; i++) {
            soma += valores[i];
        }
        return (double) soma / valores.length;
    }

    static void exibirJogadoresAcimaDaMedia(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        double media = calcularMedia(pontuacoes);
        int contador = 0;

        System.out.printf("\nJogadores acima da média (%.2f):%n", media);
        for (int i = 0; i < pontuacoes.length; i++) {
            if (pontuacoes[i] > media) {
                exibirJogador(i, nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                contador++;
            }
        }
        System.out.println("\nTotal de jogadores acima da média: " + contador);
    }

    static void exibirEstatisticas(int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        int qtd = idades.length;
        int maisVelho = idades[0];
        int maisNovo = idades[0];
        long somaIdade = 0;
        long totalVitorias = 0;
        long totalDerrotas = 0;
        int acimaDe7000 = 0;

        for (int i = 0; i < qtd; i++) {
            if (idades[i] > maisVelho) maisVelho = idades[i];
            if (idades[i] < maisNovo) maisNovo = idades[i];

            somaIdade += idades[i];
            totalVitorias += qtdVitorias[i];
            totalDerrotas += (qtdPartidas[i] - qtdVitorias[i]);

            if (pontuacoes[i] > 7000) {
                acimaDe7000++;
            }
        }

        double mediaIdade = (double) somaIdade / qtd;
        double percentualAcima7000 = ((double) acimaDe7000 / qtd) * 100;

        System.out.println("\n========== ESTATÍSTICAS GERAIS ==========");
        System.out.println("Maior idade...........................: " + maisVelho + " anos");
        System.out.println("Menor idade...........................: " + maisNovo + " anos");
        System.out.printf("Média de idade........................: %.1f anos%n", mediaIdade);
        System.out.println("Total de vitórias.....................: " + totalVitorias);
        System.out.println("Total de derrotas.....................: " + totalDerrotas);
        System.out.printf("Jogadores com mais de 7.000 pontos....: %.2f%%%n", percentualAcima7000);
        System.out.println("=========================================");
    }

    static void buscarPorNome(String[] nomes, int[] idades, int[] pontuacoes, int[] qtdPartidas, int[] qtdVitorias) {
        System.out.print("Digite o nome do jogador (ex: Jogador 42): ");
        String busca = sc.nextLine().trim();

        boolean encontrado = false;
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(busca)) {
                exibirJogador(i, nomes, idades, pontuacoes, qtdPartidas, qtdVitorias);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Jogador não localizado.");
        }
    }
}
