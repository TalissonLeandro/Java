package introduction;

public class ExDio03 {
    /*3 - Faça um algoritmo que leia dois valores inteiros A e B, se os valores de A e B forem iguais, deverá somar os dois valores,
    caso contrário devera multiplicar A por B. Ao final de qualquer um dos cálculos deve-se atribuir o resultado a uma variável C e
    imprimir seu valor na tela.*/

    public static void main(String[] args) {

        int a = 55;
        int b = 55;
        int result;

        if (a == b){
            result = a + b;
        }else{
            result = a * b;
        }

        System.out.println("O resultado foi: " + result);

    }
}
