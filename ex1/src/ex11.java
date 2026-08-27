
import java.util.Scanner;

public class ex11{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o valor da compra ");
        double n1 = ler.nextDouble();
        System.out.println("Informe o valor do desconto ");
        double n2 = ler.nextDouble();


        double desconto = n1 - n2;

        System.out.println("Compra finalizada! O total e de  R$ " + desconto);
        
    }
}

