import java.util.Scanner;
public class Questao09 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero1 = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        int numero2 = leitor.nextInt();
        int adicao = numero1 + numero2;
        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;
        int divisao = numero1 / numero2;
        System.out.println("Resultados:");
        System.out.println("Adição: " + adicao);
        System.out.println("Substração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Divisão: " + divisao);
    }
}
