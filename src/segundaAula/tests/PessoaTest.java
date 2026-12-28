package segundaAula.tests;

import segundaAula.domain.Pessoa;

public class PessoaTest {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();

        pessoa1.nome = "Rafael";
        pessoa1.idade = 17;
        pessoa1.sexo ='M';

        pessoa1.saudar();
        pessoa1.imprimirInformacoes();
    }
}
