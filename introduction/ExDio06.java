package introduction;

public class ExDio06 {

    /*6 - Faça um algoritmo que leia um valor qualquer e imprima na tela com um reajuste de 5%.*/

    public static void main(String[] args) {

        double valor = 300000;
        double reajuste = valor * 0.15;
        double resultado = valor + reajuste;

        System.out.println("Valor informado: "+ valor + ", com o reajuste de 15% ficará em: " + resultado);
    }

}
