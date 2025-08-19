import java.util.Scanner;

public class Questao18 {
    public static void main(String[] args) {
        System.out.print("Digite um número: ");
        Scanner leitor = new Scanner(System.in);
        int numero = leitor.nextInt();
        if (numero % 7 == 0){
            System.out.println("O número é múltiplo de 7.");
        } else {
            System.out.println("O número não é múltiplo de 7.");
        }
    }
}
