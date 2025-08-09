package introduction;

import java.util.Scanner;

public class Ex005 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Bem vindo ao sistema!");
        System.out.println("Digite o seu login: ");
        String login = input.nextLine();
        System.out.println("Digite a sua senha: ");
        String senha = input.nextLine();

        if (login.isBlank() || login.isEmpty() || senha.isBlank() || senha.isEmpty()){
            System.out.println("Login ou senha vazios!");
        } else if (login.equalsIgnoreCase("admin") || login.equalsIgnoreCase("Administrador")) { //equalsIgnoreCase torna a String minuscula e compara
            System.out.println("Você não pode criar um usuário de administrador!");
        }else {
            System.out.println("Seu cadastro foi feito com sucesso!");
        }


    }
}
