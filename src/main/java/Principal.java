
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
//        //Objeto para leitura dos dados
//        Scanner leitor = new Scanner(System.in);
//
//        // Entrada do intervalo
//        System.out.print("Digite o valor inicial: ");
//        long inicio = leitor.nextInt();
//
//        System.out.print("Digite o valor final: ");
//        long fim = leitor.nextInt();

        long inicio = 10;  // Valor inicial do intervalo
        long fim = 500000000;     // 500 milhões. Valor final do intervalo

        System.out.println("Números primos do intervalo " + inicio + " e " + fim + ":");

        //Inicializando o objeto que calcula os primos
        CalculaPrimo cp = new CalculaPrimo(inicio, fim);

        //Executando a thread
        Thread t1 = new Thread(cp);
        t1.start();
    }
}
