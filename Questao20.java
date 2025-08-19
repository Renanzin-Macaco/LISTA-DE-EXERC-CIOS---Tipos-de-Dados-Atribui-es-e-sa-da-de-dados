import java.util.Scanner;

public class Questao20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Quanto você ganha por hora? ");
        int ganho = leitor.nextInt();
        System.out.print("Quantas horas você trabalha no mês? ");
        int horas = leitor.nextInt();
        double salario_bruto = ganho * horas;
        double imposto_de_renda = salario_bruto * 0.11;
        double menos_ir = salario_bruto - imposto_de_renda;
        double inss = salario_bruto * 0.08;
        double menos_inss = menos_ir - inss;
        double sindicato = salario_bruto * 0.05;
        double menos_sindicato = menos_inss - sindicato;
        double salario_liquido = salario_bruto - imposto_de_renda - inss - sindicato;
        System.out.println("\nSalário Bruto: R$"+ salario_bruto);
        System.out.println("Imposto de Renda (11%): -R$"+ imposto_de_renda + "\nTotal: R$"+ menos_ir);
        System.out.println("INSS (8%): -R$"+ inss + "\nTotal: R$"+ menos_inss);
        System.out.println("Sindicato (5%): -R$" + sindicato + "\nTotal: R$"+ menos_sindicato);
        System.out.println("Salário Líquido: R$"+ salario_liquido);
    }
}
