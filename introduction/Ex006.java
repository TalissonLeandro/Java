package introduction;

import java.util.Scanner;

public class Ex006 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Bem vindo ao sistema de alistamento militar!" + "\n" + "Digite o seu nome abaixo: ");
        String nome = input.nextLine();
        System.out.println("Digite o seu sexo [M] [F]: ");
        String sexo = input.nextLine();
        System.out.println("Digite a sua idade: ");
        int idade = input.nextInt();
        input.nextLine();
        
        if ((sexo.equalsIgnoreCase("f") || sexo.equalsIgnoreCase("m")) && idade < 18){  //Ao utilizar um || e um &&, deve se colocar um parênteses
            System.out.println("Alistamento militar não permitido");
        } else if (sexo.equalsIgnoreCase("m") && idade >= 18) {
            System.out.println(nome + " seu alistamento militar é obrigatório.");
        } else if (sexo.equalsIgnoreCase("f") && idade >= 18) {
            System.out.println("Deseja se alistar? ");
            String alistar = input.nextLine();
            if (alistar.equalsIgnoreCase("sim")){
                System.out.println(nome + ", você se alistou com sucesso!");
            }else{
                System.out.println("Alistamento cancelado!");
            }
        }else {
            System.out.println("Digite valores válidos.");
        }


    }
}
