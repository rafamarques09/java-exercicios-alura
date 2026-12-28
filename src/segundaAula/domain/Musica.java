package segundaAula.domain;

public class Musica {
    public String titulo;
    public String artista;
    public int anoDeLancamento;
    public double avaliacao;
    public int numAvaliacoes;

    public void exibirFichaTecnica(){
        System.out.println("Título da música: "+titulo);
        System.out.println("Artista da música: "+artista);
        System.out.println("Ano de lançamento da música: "+anoDeLancamento);
    }

    public void avaliar(double nota){
        avaliacao += nota;
        numAvaliacoes ++;
    }

    public double calcularMedia(){
        return avaliacao / numAvaliacoes;
    }


}
