package introduction;

public class ExDio04 {

    /*4 - Faça um algoritmo que receba um número inteiro e imprima na tela o seu antecessor e o seu sucessor.*/

    public static void main(String[] args) {
        int numero = 5;
        int antecessor = numero - 1;
        int sucessor = numero + 1;

        System.out.println("Numero informado: " + numero + " seu sucessor é: " + sucessor + ", seu antecessor: " + antecessor);
    }
}
