package segundaAula.tests;

import segundaAula.domain.Carro;

public class CarroTest {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();

        meuCarro.modelo = "Duster";
        meuCarro.cor = "Branco";
        meuCarro.ano = 2015;

        meuCarro.exibriFichaTecnica();
        System.out.println("Meu carro tem "+meuCarro.calcularIdade()+" anos.");
    }
}
