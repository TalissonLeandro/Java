package introduction;

import java.util.Scanner;

public class LoginSenhaWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean dados = true;
        final String user = "Admin";
        final String password = "senhaManeira";



        while (dados){
            System.out.print("Digite o seu login: ");
            String userInput = input.nextLine();
            System.out.print("Digite sua senha: ");
            String passwordInput = input.nextLine();


            if (userInput.equals(user) && passwordInput.equals(password)){
                System.out.println("Acesso concedido! Bem vindo ao sistema!");
                dados = false;
            }else{
                System.out.print("Usuário ou senha inválidos." + "\n");
            }
        }




    }
}
