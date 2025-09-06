import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int tentativas = 0;
        int numeroDigitado = 0;
        int numeroGerado = new Random().nextInt(100);


        while (tentativas < 5) {
            System.out.println("Escolha um número de 0 a 100");
            numeroDigitado = leitor.nextInt();
            tentativas++;



        if (numeroDigitado == numeroGerado) {
            System.out.println("Parabéns, você acertou!");
            break;
        } else if (numeroDigitado < numeroGerado) {
            System.out.println("O número gerado é maior do que " + numeroDigitado);
        } else {
            System.out.println("O número gerado é menor do que " + numeroDigitado);

            if (tentativas == 5 && numeroDigitado != numeroGerado) {
                System.out.println("Você perdeu! o número era: " + numeroGerado);
            }
        }
        }
    }
}


