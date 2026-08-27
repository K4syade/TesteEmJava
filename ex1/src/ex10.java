
import java.util.Scanner;

public class ex10{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe a primeira nota ");
        double n1 = ler.nextDouble();
        System.out.println("Informe a segunda nota ");
        double n2 = ler.nextDouble();
        System.out.println("Informe a terceira nota ");
        double n3 = ler.nextDouble();
        System.out.println("Informe a quarta nota ");
        double n4 = ler.nextDouble();
        System.out.println("Informe a quinta nota ");
        double n5 = ler.nextDouble();


        double media = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("A media e " + media);
        
    }
}

