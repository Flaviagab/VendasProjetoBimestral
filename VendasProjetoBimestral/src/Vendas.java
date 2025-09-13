import java.util.Scanner;

public class Vendas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos produtos deseja cadastrar? ");
        int quantidadeProdutos = scanner.nextInt();
        scanner.nextLine();

        String[] nomes = new String[quantidadeProdutos];

        System.out.println("\n=== CADASTRO DOS PRODUTOS ===");
        for (int i = 0; i < quantidadeProdutos; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        System.out.println("\n=== COLETA DE DADOS ===");


        double[] precosCusto = coletarDadosNumericos(nomes, "Preço de Custo", scanner);

        double[] precosVenda = coletarDadosNumericos(nomes, "Preço de Venda", scanner);

        double[] quantidadesVendidas = coletarDadosNumericos(nomes, "Quantidade Vendida", scanner);

        double[] lucrosTotais = calcularLucrosPorProduto(precosCusto, precosVenda, quantidadesVendidas);

        String[] statusVendas = definirStatusVenda(lucrosTotais);

        System.out.println("\n=== RELATÓRIO DE VENDAS ===");
        apresentarRelatorioVendas(nomes, lucrosTotais, statusVendas);

        scanner.close();
    }

    public static double[] coletarDadosNumericos(String[] nomes, String tipoDado, Scanner scanner) {
        double[] valores = new double[nomes.length];

        for (int i = 0; i < nomes.length; i++) {
            double valor;
            do {
                System.out.print("Digite o " + tipoDado + " para o produto " + nomes[i] + ": R$ ");
                valor = scanner.nextDouble();

                if (valor < 0) {
                    System.out.println("Erro: O valor deve ser maior ou igual a zero. Tente novamente.");
                }
            } while (valor < 0);

            valores[i] = valor;
        }

        return valores;
    }

    public static double[] calcularLucrosPorProduto(double[] precosCusto, double[] precosVenda, double[] quantidadesVendidas) {
        double[] lucrosTotais = new double[precosCusto.length];

        for (int i = 0; i < precosCusto.length; i++) {
            lucrosTotais[i] = (precosVenda[i] - precosCusto[i]) * quantidadesVendidas[i];
        }

        return lucrosTotais;
    }

    public static String[] definirStatusVenda(double[] lucrosTotais) {
        String[] statusVendas = new String[lucrosTotais.length];

        for (int i = 0; i < lucrosTotais.length; i++) {
            if (lucrosTotais[i] > 0) {
                statusVendas[i] = "Lucro";
            } else if (lucrosTotais[i] < 0) {
                statusVendas[i] = "Prejuízo";
            } else {
                statusVendas[i] = "Equilíbrio";
            }
        }

        return statusVendas;
    }


    public static void apresentarRelatorioVendas(String[] nomes, double[] lucrosTotais, String[] statusVendas) {
        System.out.println("PRODUTO | LUCRO TOTAL | STATUS");
        System.out.println("--------|-------------|--------");

        for (int i = 0; i < nomes.length; i++) {
            System.out.printf("%-7s | R$ %8.2f | %-6s%n",
                    nomes[i],
                    lucrosTotais[i],
                    statusVendas[i]);
        }

        double lucroTotalGeral = 0;
        int produtosComLucro = 0;
        int produtosComPrejuizo = 0;
        int produtosEmEquilibrio = 0;

        for (int i = 0; i < lucrosTotais.length; i++) {
            lucroTotalGeral += lucrosTotais[i];

            if (lucrosTotais[i] > 0) {
                produtosComLucro++;
            } else if (lucrosTotais[i] < 0) {
                produtosComPrejuizo++;
            } else {
                produtosEmEquilibrio++;
            }
        }

        System.out.println("\n=== RESUMO ESTATÍSTICO ===");
        System.out.printf("Lucro Total Geral: R$ %.2f%n", lucroTotalGeral);
        System.out.println("Produtos com Lucro: " + produtosComLucro);
        System.out.println("Produtos com Prejuízo: " + produtosComPrejuizo);
        System.out.println("Produtos em Equilíbrio: " + produtosEmEquilibrio);
    }
}