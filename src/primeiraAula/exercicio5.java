package primeiraAula;

public class exercicio5 {
    public static void main(String[] args) {
        double precoProduto = 4.99;
        int quantidade = 43;

        double valorTotal = precoProduto * quantidade;
        String mensagem = String.format("O valor total de %d produtos, onde cada um custa %.2f é: %.2f",quantidade, precoProduto, valorTotal);
        System.out.println(mensagem);
    }
}
