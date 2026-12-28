package segundaAula.tests;

import segundaAula.domain.Musica;

public class MusicaTest {
    public static void main(String[] args) {
        Musica musica1 = new Musica();

        musica1.titulo = "Sure Thing";
        musica1.artista = "Miguel";
        musica1.anoDeLancamento = 2010;

        musica1.exibirFichaTecnica();

        musica1.avaliar(9);
        musica1.avaliar(5);
        musica1.avaliar(10);
        musica1.avaliar(6);
        musica1.avaliar(9);

        System.out.println("A avaliação média é: "+musica1.calcularMedia());

    }
}
