package introduction;

public class WhileEx {

    public static void main(String [] args){
        int numero = 1000;
        int contador = 1;

        while(contador <= numero){
           if (contador % 2 != 0){

               System.out.print(contador);

           }
            contador++;
        }
    }
}
