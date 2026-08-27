import java.util.Scanner;

public class ex18 {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
       System.out.println("me informe quantos acais pequenos voce deseja comprar:");
        int acaiPequeno = ler.nextInt();
        
        System.out.println("me informe quantos acais medios voce deseja comprar:");
        int acaiMedio = ler.nextInt();

        System.out.println("me informe quantos acais grandes voce deseja comprar:");
        int acaiGrande = ler.nextInt();

        double precoTotal = (acaiPequeno * 13.5) + (acaiMedio * 15.0) + (acaiGrande * 17.50);

        System.out.println("O preco total da sua compra e: R$ " + precoTotal);
    };
};