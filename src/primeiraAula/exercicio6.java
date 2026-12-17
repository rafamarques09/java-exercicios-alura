package primeiraAula;

public class exercicio6 {
    public static void main(String[] args) {
        double valorEmDolares = 400;
        double valorDolaresParaReais = valorEmDolares * 4.94;

        String mensagem = String.format("%.2f dólares são %.2f reais", valorEmDolares, valorDolaresParaReais);
        System.out.println(mensagem);
    }
}
