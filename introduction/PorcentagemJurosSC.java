package introduction;

public class PorcentagemJurosSC {

    public static void main(String[] args) {

        String conta = "poupanca";

        switch (conta){
            case "poupanca":
               System.out.print("Para contas do tipo poupanca, oferecemos juros de 0.5%");
               break;
            case "corrente":
                System.out.print("Para contas corrente, oferecemos juros de 0.02%");
                break;
            case "investimento":
                System.out.print("Para do tipo investimento, oferecemos juros de 0.01%");
                break;
            default: System.out.print("Digite uma conta válida");
            break;
        }
    }
}
