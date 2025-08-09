package introduction;

import java.util.Scanner;

public class CalculoSalario {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Bem vindo ao cálculo de salário, digite quanto você ganha: ");
        double salario = scanner.nextDouble();
        System.out.print("Agora digite a porcentagem que você quer calcular: ");
        int porcentagem = scanner.nextInt();

        int resultado = (int) ((salario*porcentagem)/100);
        double desconto = salario - resultado;

        System.out.print("A porcentagem do salário indicado é: " + resultado + "\n" + "Após esse desconto, seu salário ficará em: " + desconto);

    }
}
