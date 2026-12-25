package primeiraAula;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int opcao = 0;

        System.out.println("""
                Digite o número da opção que deseja:
                1. Calcular a área do quadrado
                2. Calcular a área do círculo
                """);
        opcao = leitura.nextInt();
        
        if (opcao == 1){
            double ladoDoQuadrado = 0;
            while(ladoDoQuadrado <= 0) {
                System.out.println("Informe a medida do lado do quadrado: ");
                ladoDoQuadrado = leitura.nextDouble();
            }
            double areaDoQuadrado = ladoDoQuadrado * ladoDoQuadrado;
            System.out.println("A área do quadrado é "+areaDoQuadrado);
        } else if (opcao == 2) {
            double raioDoCirculo = 0;
            while(raioDoCirculo <= 0) {
                System.out.println("Informe a medida do raio do círculo: ");
                raioDoCirculo = leitura.nextDouble();
            }
            double areaDoCirculo = Math.PI * (raioDoCirculo * raioDoCirculo);
            System.out.println("A área do círculo é "+areaDoCirculo);
        } else{
            System.out.println("Não existe esta opção, tente novamente.");
        }
        leitura.close();
    }
}
