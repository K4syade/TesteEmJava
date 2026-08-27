import java.util.Scanner;

public class ex20 {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o salario base:");
        double salarioBase = ler.nextDouble();

        System.out.println("Informe o bonus mensal em porcentagem:");
        double bonus = ler.nextDouble();

        System.out.println("Informe o total de descontos em reais:");
        double descontos = ler.nextDouble();
        
        double valorBonus = salarioBase * bonus / 100;
        double salarioBruto = salarioBase + valorBonus;
        double salarioLiquido = salarioBruto - descontos;
        
        
        System.out.printf("Salario liquido: R$ " + salarioLiquido + " Reais");
       
        
    };
};