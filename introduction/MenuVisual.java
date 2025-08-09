package introduction;

import java.util.Scanner;

public class MenuVisual {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int escolha = 0;

        while (escolha < 3){
            System.out.print("Bem vindo ao seu menu!");
            System.out.println("O que deseja fazer? " + "\n" + "[1] - Calcular Imposto" + "\n" + "[2] - Depositar Salário" + "\n" + "[3] - Sair");
            escolha = input.nextInt();


        }



    }
}
