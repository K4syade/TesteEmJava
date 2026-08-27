
import java.util.Scanner;

public class ex17{
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

      
        System.out.println("Informe quantos acais vai levar");
        int quantidade = ler.nextInt();
        double valorAcai = 13.5;
        double quantValorAcai = quantidade * valorAcai;
        System.out.println("Total a pagar e R$ " + quantValorAcai);
        
    }
}

