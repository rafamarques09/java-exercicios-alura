package primeiraAula;

import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = leitura.nextInt();

        if (numero > 0 ){
            System.out.println("Número positivo");
        }else if (numero < 0){
            System.out.println("Número negativo");
        } else {
            System.out.println("0 não é positivo nem negativo");
        }
    }
}
