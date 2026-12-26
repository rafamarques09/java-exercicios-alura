package primeiraAula;
import java.util.Random;
import java.util.Scanner;

public class Desafio1 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        int numeroAleatorio = new Random().nextInt(100);
        int tentativa = 0;
        int contagemTentativas = 0;

        while(contagemTentativas < 5){
            System.out.println("Adivinhe o número entre 0 a 100 ");
            tentativa = leitura.nextInt();
            contagemTentativas++;
            if(tentativa == numeroAleatorio){
                System.out.println("Parabens você acertou o número ("+numeroAleatorio+") com "+contagemTentativas+" tentativas");
                break;
            } else if (tentativa > numeroAleatorio) {
                System.out.println("O número é menor que "+tentativa);
            } else {
                System.out.println("O número é maior que "+tentativa);
            }
        }
        if (contagemTentativas == 5 && tentativa != numeroAleatorio){
            System.out.println("Você não conseguiu acertar o número aleatório em 5 tentativas.");
        }
        leitura.close();
    }
}
