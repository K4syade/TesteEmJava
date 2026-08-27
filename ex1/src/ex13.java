
import java.util.Scanner;

public class ex13{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o peso em kilos");
        System.out.println("Para converter em gramas");

        double n1 = ler.nextDouble();
       
        double peso = n1*1000 ;

        System.out.println(peso);
        
    }
}

