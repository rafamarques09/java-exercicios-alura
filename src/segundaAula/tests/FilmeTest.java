package segundaAula.tests;

import segundaAula.domain.Filme;

public class FilmeTest {
    public static void main(String[] args) {
        Filme filme1 = new Filme();

        filme1.nome = "Top Gun";
        filme1.anoDeLancamento = 1990;

        filme1.exibirFichaTecnica();
        filme1.avaliar(5);
        filme1.avaliar(10);
        filme1.avaliar(5);
        filme1.avaliar(4);

        System.out.println(filme1.pegaMedia());

        System.out.println(filme1.totalDeAvaliacoes);

        Filme filme2 = new Filme();

        filme2.nome = "Avengers Doomsday";
        filme2.anoDeLancamento = 2026;

        filme2.exibirFichaTecnica();
        filme2.avaliar(10);
        filme2.avaliar(10);
        filme2.avaliar(5);
        filme2.avaliar(4);

        System.out.println(filme2.pegaMedia());

        System.out.println(filme2.totalDeAvaliacoes);
    }
}
