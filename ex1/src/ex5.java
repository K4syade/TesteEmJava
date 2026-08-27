
import java.util.Scanner;

public class ex5{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado quadrado ");
        int num1 = ler.nextInt();
        int quad = num1 * num1;

        System.out.println("A area do quadrado e "+ quad);
        
    }
}
