import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("---------CALCULO DO CUSTO DO CARRO NOVO---------");
        System.out.println("----------------------------------------------------");
        System.out.print("Digite o custo do carro novo de fabrica: ");

        double custoFabrica = entrada.nextDouble();
        double custoDistribuidor = ((0.28 * custoFabrica) + custoFabrica);
        double custoFinal = (custoDistribuidor + (0.45 *  custoDistribuidor));
        
        System.out.println(" --------------------------------------------" );

        System.out.printf("O custo do seu carro novo e: %.2f" , custoFinal);
        
    }
}