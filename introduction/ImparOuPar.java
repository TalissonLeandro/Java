package introduction;
/* Dado um número inteiro, imprima se ele é impar ou par*/

import java.util.Scanner;

public class ImparOuPar {


    public static void main(String[] args) {

        String continuar;

        do {
            Scanner scn = new Scanner(System.in);

            System.out.println("Olá, Digite um número abaixo e informarei se é impar ou par!");
            int numero = scn.nextInt();

            if(numero % 2 == 0){
                System.out.println("O número" + numero + " é par!");
            }else{
                System.out.println("O número" + numero + " é impar!");
            }

            System.out.println("Deseja continuar? [S] / [N] ");
            scn.nextLine();
            continuar = scn.nextLine();

        }while(continuar.equalsIgnoreCase("S"));


    }
}
