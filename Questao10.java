public class Questao10 {
    public static void main(String[] args) {
        double valor = 500.50;
        System.out.println("Seu valor atual é: " + valor);
        double deposito = valor + 300.25;
        System.out.println("Você realizou um depósito de R$300,25");
        System.out.println("Seu valor atual é: " + deposito);
        double saque = deposito - 150.75;
        System.out.println("Você realizou um saque de R$150,75");
        System.out.println("Seu valor atual é: " + saque);
    }
}
