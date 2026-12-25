package primeiraAula;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Informe um número para descobrir a tabuada de 1 a 10: ");
        int numeroTabuada = leitura.nextInt();

        for (int i = 1; i <= 10; i++){
            int resultadoMultiplicacao = numeroTabuada * i;
            System.out.println(numeroTabuada+ " x "+i+" = "+resultadoMultiplicacao);
        }
        leitura.close();
    }
}
