import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaMoeda consulta = new ConsultaMoeda();
        int opcao = -1;

        String menu = """
                ====================================================
                   🪙  CONVERSOR DE MOEDAS INTERNACIONAL  🪙
                ====================================================
                  Selecione a conversão desejada:
                  
                  [1] Real Brasileiro (BRL)  -> Dólar (USD)
                  [2] Dólar (USD)            -> Real Brasileiro (BRL)
                  [3] Real Brasileiro (BRL)  -> Libra Esterlina (GBP)
                  [4] Libra Esterlina (GBP)  -> Real Brasileiro (BRL)
                  [5] Dólar (USD)            -> Peso Argentino (ARS)
                  [6] Peso Argentino (ARS)   -> Dólar (USD)
                  [0] Sair do Sistema
                ====================================================
                """;

        while (opcao != 0) {
            System.out.print(menu);
            System.out.print("➤ Digite sua opção: ");

            // Validação para evitar que o programa quebre se o usuário digitar letras
            if (!leitura.hasNextInt()) {
                System.out.println("\n❌ Entrada inválida. Por favor, digite um número.\n");
                leitura.next();
                continue;
            }

            opcao = leitura.nextInt();

            if (opcao == 0) {
                System.out.println("\nEncerrando o sistema. Até logo!");
                break;
            }

            if (opcao < 0 || opcao > 6) {
                System.out.println("\n⚠️ Opção indisponível! Escolha um número entre 0 e 6.\n");
                continue;
            }

            System.out.print("➤ Digite o valor para conversão: ");
            if (!leitura.hasNextDouble()) {
                System.out.println("\n❌ Valor numérico inválido.\n");
                leitura.next();
                continue;
            }
            double valorParaConverter = leitura.nextDouble();

            System.out.println("\n⏳ Processando conversão...");

            try {
                switch (opcao) {
                    case 1 -> exibirConversao("BRL", "USD", valorParaConverter, consulta);
                    case 2 -> exibirConversao("USD", "BRL", valorParaConverter, consulta);
                    case 3 -> exibirConversao("BRL", "GBP", valorParaConverter, consulta);
                    case 4 -> exibirConversao("GBP", "BRL", valorParaConverter, consulta);
                    case 5 -> exibirConversao("USD", "ARS", valorParaConverter, consulta);
                    case 6 -> exibirConversao("ARS", "USD", valorParaConverter, consulta);
                }
            } catch (Exception e) {
                System.out.println("\n❌ Erro ao processar: " + e.getMessage() + "\n");
            }
        }
        leitura.close();
    }

    public static void exibirConversao(String base, String destino, double valor, ConsultaMoeda consulta) {
        String json = consulta.buscaMoeda(base);
        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

        JsonObject taxas = jsonObject.get("conversion_rates").getAsJsonObject();
        double taxa = taxas.get(destino).getAsDouble();
        double resultado = valor * taxa;

        // Saída formatada e alinhada
        System.out.printf("""
                ----------------------------------------------------
                ✅ RESULTADO: %.2f [%s] equivale a %.2f [%s]
                ----------------------------------------------------
                %n""", valor, base, resultado, destino);
    }
}