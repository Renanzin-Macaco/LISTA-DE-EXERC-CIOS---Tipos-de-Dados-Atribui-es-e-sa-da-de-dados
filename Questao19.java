import java.util.Scanner;

public class Questao19 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite sua primeira nota: ");
        float nota1 = leitor.nextFloat();
        System.out.print("Digite sua segunda nota: ");
        float nota2 = leitor.nextFloat();
        System.out.print("Digite sua terceira nota: ");
        float nota3 = leitor.nextFloat();
        System.out.print("Digite sua quarta nota: ");
        float nota4 = leitor.nextFloat();
        float soma = nota1 + nota2 + nota3 + nota4;
        float media = soma / 4;
        System.out.print("Sua média geral é: " + media);
    }
}

