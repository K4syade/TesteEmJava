
import java.util.Scanner;

public class ex7{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado do triangulo ");
        double num1 = ler.nextDouble();
        System.out.println("Informe o tamanho da base do triangulo ");
        double num2 = ler.nextDouble();
        double triangulo = (num1 * num2) / 2;

        System.out.println("A area do retangulo e " + triangulo);
        
    }
}
