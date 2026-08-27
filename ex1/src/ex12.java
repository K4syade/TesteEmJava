
import java.util.Scanner;

public class ex12{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o valor da compra ");
        double n1 = ler.nextDouble();
        System.out.println("Informe o valor do desconto em porcentagem ");
        double n2 = ler.nextDouble();

        //num sei nem se era assim
        double porcentagem = n1*n2/100 ;
        double valor = n1 - porcentagem;


        System.out.println("Compra finalizada! O total e de  R$ " + valor);
        
    }
}

