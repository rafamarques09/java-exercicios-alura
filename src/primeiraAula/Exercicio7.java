package primeiraAula;

public class Exercicio7 {
    public static void main(String[] args) {
        double precoOriginal = 350;
        double percentualDesconto = 20;
        double valorDesconto = (percentualDesconto/100) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;

        String mensagem = String.format("O preço original era %.2f reais e com %.2f%% de desconto ficou %.2f reais.",precoOriginal, percentualDesconto, novoPreco);
        System.out.println(mensagem);
    }
}
