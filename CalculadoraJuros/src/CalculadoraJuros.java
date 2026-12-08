import java.util.Locale;
import java.util.Scanner;

/**
 * <h1>Calculadora de Juros</h1>
 * Realiza o cálculo de juros simples e compostos com base no valor investido, taxa de juros e tempo de investimento em meses.
 * 
 * @author Gabriela Nascimento
 * @version 1.0
 * @since 2026-12-08
 */

public class CalculadoraJuros {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner (System.in).useLocale(Locale.US);
        final String NOME_BANCO = "Banco Lucra Mais";
        System.out.println("---CALCULADORA DE JUROS---");
        System.out.println("Digite o seu nome: ");
        String nome = scan.nextLine();
        System.out.println("Digite o valor investido: ");
        double valorInvestido = scan.nextDouble();
        System.out.println("Digite a taxa de juros em %: ");
        double taxa = scan.nextDouble();
        System.out.println("Digite o tempo de investimento em meses: ");
        int meses = scan.nextInt();
        
       
        double montanteSimples = calcularMontanteSimples(valorInvestido, taxa, meses);
        double montanteComposto = calcularMontanteComposto(valorInvestido, taxa, meses);
        String rendeuMais = (montanteComposto > montanteSimples) ? "Os juros compostos renderam mais!" : (montanteComposto < montanteSimples) ? "Os juros simples renderam mais!" : "Ambos os juros renderam o mesmo valor!";
        System.out.println("\n---RESULTADO---");
        System.out.printf("O valor investido foi: %.2f\n", valorInvestido);
        System.out.println(nome + " aqui está seu resultado:");
        System.out.printf("O montante final com juros simples é: %.2f (juros: %.2f)\n", montanteSimples, calcularJurosSimples(valorInvestido, taxa, meses));
        System.out.printf("O montante final com juros compostos é: %.2f (juros: %.2f)\n", montanteComposto, calcularJurosCompostos(valorInvestido, taxa, meses));
        System.out.printf("A diferença entre os montantes é: %.2f\n", (montanteComposto - montanteSimples));
        System.out.println(rendeuMais);
        System.out.println("Obrigado por utilizar a calculadora de juros do " + NOME_BANCO + "!");
        System.out.println("==================================");
        scan.close();
   
    }

     /**
         * @param valorInvestido O valor investido
         * @param taxa A taxa de juros
         * @param meses O tempo de investimento em meses
         * @return O juros simples calculado com base no valor investido, taxa de juros e tempo de investimento em meses
         */
    public static double calcularJurosSimples(double valorInvestido, double taxa, int meses){
       
        return calcularMontanteSimples(valorInvestido, taxa, meses) - valorInvestido;
    }

    /**
         * @param valorInvestido O valor investido
         * @param taxa A taxa de juros
         * @param meses O tempo de investimento em meses
         * @return O juros compostos calculado com base no valor investido, taxa de juros e tempo de investimento em meses
         */
    public static double calcularJurosCompostos(double valorInvestido, double taxa, int meses) {
        
        return calcularMontanteComposto(valorInvestido, taxa, meses) - valorInvestido;
    }
    

    /**
     * @param valorInvestido O valor investido
     * @param taxa A taxa de juros
     * @param meses O tempo de investimento em meses
     * @return O montante final calculado com base no valor investido, taxa de juros e tempo de investimento em meses
     */
    public static double calcularMontanteSimples(double valorInvestido, double taxa, int meses) {
        return valorInvestido * (1 + (taxa / 100) * meses);
    }

    /**
     * @param valorInvestido O valor investido
     * @param taxa A taxa de juros
     * @param meses O tempo de investimento em meses
     * @return O montante final calculado com base no valor investido, taxa de juros e tempo de investimento em meses
     */
    public static double calcularMontanteComposto(double valorInvestido, double taxa, int meses) {
        return valorInvestido * Math.pow((1 + (taxa / 100)), meses);
    }




}
