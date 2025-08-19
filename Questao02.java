import java.util.Scanner;
public class Questao02 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero1 = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        int numero2 = leitor.nextInt();
        int soma = numero1 + numero2;
        System.out.print(soma);
    }
}

