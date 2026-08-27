
import java.util.Scanner;

public class ex6{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado do retangulo ");
        int num1 = ler.nextInt();
        System.out.println("Informe o tamanho da base do retangulo ");
        int num2 = ler.nextInt();
        int retangulo = num1 * num2;

        System.out.println("A area do retangulo ("+ num1 + " por "+ num2 +") e " + retangulo);
        
    }
}
