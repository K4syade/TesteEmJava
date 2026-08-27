
import java.util.Scanner;

public class ex4{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe um numero ");
        double num1 = ler.nextDouble();
        double div = num1 / 2;

        System.out.println("O metade de "+ num1 + " e " + div);
        
    }
}
