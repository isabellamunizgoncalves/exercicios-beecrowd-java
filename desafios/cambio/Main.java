import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual o valor do dólar?");
        double valorDolar = sc.nextDouble();

        System.out.println("Quantos dólares serão comprados?");
        double quantidaEmReais = sc.nextDouble();

        

        System.out.printf("Valor a ser pago em reais = %.2f%n",Cambio.conversao(valorDolar,quantidaEmReais));
    }
}