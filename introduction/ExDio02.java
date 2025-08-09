package introduction;

import java.util.Scanner;

public class ExDio02 {
    /*2 - Faça um algoritmo para receber um número qualquer e imprimir na tela se o número é par ou ímpar, positivo ou negativo.*/

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número abaixo: ");
        int numero = input.nextInt();
        int result = numero % 2;

        if (numero > 0 && result == 0){
            System.out.println("O número: " + numero + " é um número Par positivo!");
            if (result != 0){
                System.out.println("O número: " + numero + " é um número Impar positivo!");
            }
        }

    }
}
