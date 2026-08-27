
import java.util.Scanner;

public class ex8{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado do octagono ");
        int num1 = ler.nextInt();
       
        int octagono = num1 * 8;

        System.out.println("O perimetro do octagono e " + octagono);
        
    }
}
