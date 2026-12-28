package segundaAula.domain;

public class Filme {
    public String nome;
    public int anoDeLancamento;
    public int duracaoEmMinutos;
    public boolean incluidoNoPlano;
    public double somaDasAvalicoes;
    public int totalDeAvaliacoes;

    public void exibirFichaTecnica(){
        System.out.println("Nome do filme: "+nome);
        System.out.println("Ano de lançamento do filme: "+anoDeLancamento);
    }

    public void avaliar(double nota){
        somaDasAvalicoes += nota;
        totalDeAvaliacoes ++;
    }

    public double pegaMedia(){
        return somaDasAvalicoes / totalDeAvaliacoes;
    }
}
