package introduction;

public class ExDio07 {

    /*7 - Faça um algoritmo que leia dois valores booleanos (lógicos) e determine se ambos são VERDADEIRO ou FALSO.*/

    public static void main(String[] args) {

        boolean b1 = false;
        boolean b2 = false;

        if (b1 == true && b2 == true){
            System.out.println("Ambos são TRUE");
        } else if (b1 == false && b2 == false) {
            System.out.println("Um dos 2 é FALSE");
        }else {
            System.out.println("Ambos são FALSE");
        }
    }
}
