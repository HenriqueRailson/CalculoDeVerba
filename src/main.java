import java.util.Scanner;


public class main {
    public static void main(String[] args) {
        // Inicializa o Scanner e define o Locale para US para garantir que o ponto '.'
        // seja usado como separador decimal (ex: 150.50)
        Scanner leitor = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("        Cálculo de Verba e Lucro");
        System.out.println("=========================================");

        // 1. Pede e lê o Preço Sugerido
        System.out.print("1. Digite o Preço Sugerido (R$): ");
        double precoSugerido = leitor.nextDouble();

        // 2. Pede e lê o Custo do Produto
        System.out.print("2. Digite o Custo do Produto (R$): ");
        double custo = leitor.nextDouble();

        // 3. Pede e lê a Quantidade
        System.out.print("3. Digite a Quantidade de Produtos: ");
        int quantidade = leitor.nextInt();

        // ===============================================
        // CÁLCULOS
        // ===============================================

        // 4. Cálculo 1: Preço Sugerido dividido por 1.2 (para remover 20% de impostos/margem)
        // Isso é o preço líquido que entra na margem de cálculo.
        double precoLiquido = precoSugerido / 1.2;

        // 5. Cálculo 2: Verba por Unidade
        // Verba = (Preço Sugerido / 1.2) - Custo
        double verbaPorUnidade = custo - precoLiquido;

        // 6. Cálculo 3: Verba Total
        // Verba Total = Verba por Unidade * Quantidade
        double verbaTotal = verbaPorUnidade * quantidade;

        // ===============================================
        // RESULTADO
        // ===============================================

        System.out.println("\n--- RESULTADO DA VENDA ---");
        // Uso de printf para formatar a saída com 2 casas decimais (R$ xx.xx)

        System.out.printf("Preço Líquido (%.2f / 1.2): R$ %.2f\n", precoSugerido, precoLiquido);
        System.out.printf("Verba por Unidade (Lucro Bruto): R$ %.2f\n", verbaPorUnidade);
        System.out.println("-----------------------------------------");
        System.out.printf("Verba/Lucro Total (por %d unid.): R$ %.2f\n", quantidade, verbaTotal);
        System.out.println("=========================================");


        System.out.println("\n =====Desenvolvido Por Henrique Railson=====");

        leitor.close();
    }
}
