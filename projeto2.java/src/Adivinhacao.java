
import java.util.Scanner;

public class Adivinhacao {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeroSecreto = 7;
        int chute;
        System.out.println("Tente adivinhar o número secreto (entre 0 e 10): ");
        chute = teclado.nextInt();
        if (chute == numeroSecreto) {
            System.out.println("Parabéns! Você adivinhou o número secreto.");
        } else {
            System.out.println("Que pena! O número secreto era " + numeroSecreto + ".");
        }
    }
}
