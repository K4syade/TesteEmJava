
import java.util.Scanner;

public class ex15{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o valor ");
        double n1 = ler.nextDouble();
        System.out.println("Informe a quantidade de parcelas");
        int n2 = ler.nextInt();
       
        double parcelado = n1/n2;

        System.out.println("Sua compra de R$ " + n1 + " em " + n2+"X" + " de R$ " +parcelado + " foi concluida."
        );
        
    }
}

