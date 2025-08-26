import java.util.Random;
import java.util.Scanner;

public class Des1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random =  new Random();

        int certo = new Random().nextInt(100);
        int tentativas = 0;

        while (tentativas != 5){
            System.out.println("Digite um numero: ");
            int valor = scanner.nextInt();

            if (valor == certo){
                System.out.println("Voce acertou " +valor);
                break;
            }
            else {
                tentativas++;
            }
        }
        System.out.println("Valor certo " +certo);
    }
}
