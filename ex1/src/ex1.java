
import java.util.Scanner;

public class ex1{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe um numero para soma ");
        int num1 = ler.nextInt();
        System.out.println("Informe outro numero para somar");
        int num2 = ler.nextInt();

        int soma = num1 + num2;

        System.out.println("A soma de "+ num1 + " + " + num2 + " e " + soma);
        
    }
}
