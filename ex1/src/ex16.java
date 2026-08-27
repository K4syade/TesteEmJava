
import java.util.Scanner;

public class ex16 {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a capacidade do tanque (em litros):");
        int capacidadeTanque = ler.nextInt();
        
        System.out.println("Digite o consumo (km/l):");
        int consumo = ler.nextInt();

        System.out.println("Digite a distância a percorrer (em km):");
        int distancia = ler.nextInt();

        int distanciaPorL = capacidadeTanque * consumo;
        int paradas = distancia / distanciaPorL + 1;

        System.out.println("Voce precisara fazer " + paradas + " paradas para abastecer.");
    };
};
