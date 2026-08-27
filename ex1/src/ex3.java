
import java.util.Scanner;

public class ex3{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe um numero ");
        int num1 = ler.nextInt();
        int triplo = num1 * 3;

        System.out.println("O triplo de "+ num1 + " e " + triplo);
        
    }
}
