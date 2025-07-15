import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String menu = """
                        *******************************************************************************
                        Seja Bem-vindo(a) ao Conversor de Moedas:
                        
                        1) Dólar ==> Peso Argentino
                        2) Peso Argentino ==> Dólar
                        3) Dólar ==> Real Brasileiro
                        4) Real Brasileiro ==> Dólar
                        5) Dólar ==> Peso Colombiano
                        6) Peso Colombiano ==> Dólar
                        7) Sair
                        Escolha uma opção válida:
                        *******************************************************************************
                        
                        """;
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;
        var moedaOriginal = "";
        var moedaConvertida = "";
        double valor = 0;
        ConverteMoeda conversor = new ConverteMoeda();

        while(opcao !=7) {
            try {
                System.out.println(menu);
                opcao = leitor.nextInt();
                if(opcao>0 && opcao<7) {
                    System.out.println("Digite o valor que deseja converter: ");
                    valor = leitor.nextDouble();
                }
                switch (opcao) {
                    case 1:
                        System.out.println(conversor.dolarParaPesoArgentino(valor));
                        break;
                    case 2:
                        System.out.println(conversor.pesoArgentinoParaDolar(valor));
                        break;
                    case 3:
                        System.out.println(conversor.dolarParaReal(valor));
                        break;
                    case 4:
                        System.out.println(conversor.realParaDolar(valor));
                        break;
                    case 5:
                        System.out.println(conversor.dolarParaPesoColombiano(valor));
                        break;
                    case 6:
                        System.out.println(conversor.pesoColombianoParaDolar(valor));
                        break;
                    case 7:
                        System.out.println("Finalizando aplicação!");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Tipo de Entrada Inválida!");
                leitor.next();
            }
        }
    leitor.close();
    }
}