package introduction;

public class ExDio01 {
   /*1 - Faça um algoritmo que leia os valores de A, B, C e em seguida imprima na tela a soma entre A e B é mostre se a soma é menor que C.*/

    public static void main(String[] args) {
        int a = 5;
        int b = 12;
        int c = 21;
        int soma = a + b;

        if (soma > c){
            System.out.println("O resultado de A + B é: " + soma+", a soma de A + B é maior que C!");
        } else if (soma == c) {
            System.out.println("O resultado de A + B é: " + soma+", a soma de A + B é Igual a C!");
        } else{
            System.out.println("O resultado de A + B é: " + soma+", a soma de A + B é menor que C!");
        }
    }
}
