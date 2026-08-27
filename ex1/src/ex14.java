
import java.util.Scanner;

public class ex14{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o valor a ser convertido em dolar");
        double n1 = ler.nextDouble();
       
        double camb = n1/5.16;

        System.out.println(camb);
        
    }
}

