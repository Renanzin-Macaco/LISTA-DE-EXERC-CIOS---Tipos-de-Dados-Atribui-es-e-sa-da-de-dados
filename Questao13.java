import java.util.Scanner;

public class Questao13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numero = leitor.nextInt();
        if (numero > 0 && numero < 10){
            System.out.println("O número está entre 0 e 10");
        } else {
            System.out.println("O número não está entre 0 e 10");
        }
    }
}