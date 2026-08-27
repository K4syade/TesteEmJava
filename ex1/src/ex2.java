
import java.util.Scanner;

public class ex2{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe um numero ");
        int num1 = ler.nextInt();
        int dobro = num1 * 2;

        System.out.println("O dobro de "+ num1 + " e " + dobro);
        
    }
}
