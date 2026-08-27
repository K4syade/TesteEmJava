
import java.util.Scanner;

public class ex9{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe a primeira nota ");
        double n1 = ler.nextDouble();
        System.out.println("Informe a segunda nota ");
        double n2 = ler.nextDouble();
        System.out.println("Informe a terceira nota ");
        double n3 = ler.nextDouble();
        double media = (n1 + n2 + n3) / 3;

        System.out.println("A media e " + media);
        
    }
}

