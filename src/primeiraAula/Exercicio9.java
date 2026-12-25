package primeiraAula;

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        int primeiroNumero;
        int segundoNumero;

        System.out.println("Digite um número para comparar: ");
        primeiroNumero = leitura.nextInt();

        System.out.println("Digite outro número para comparar: ");
        segundoNumero = leitura.nextInt();

        if(primeiroNumero == segundoNumero){
            System.out.println("Os dois números digitados são iguais");
        } else if (primeiroNumero > segundoNumero) {
            System.out.println("O primeiro número digitado é maior");
        } else{
            System.out.println("O segundo número digitado é maior");
        }
        leitura.close();
    }
}
