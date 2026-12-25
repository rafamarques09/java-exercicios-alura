package primeiraAula;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um número inteiro para saber se ele é par ou ímpar: ");
        int numero = leitura.nextInt();

        if (numero % 2 == 0){
            System.out.println("O número é par");
        }else{
            System.out.println("O número é ímpar");
        }
        leitura.close();
    }
}
