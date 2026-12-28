package segundaAula.tests;

import segundaAula.domain.Aluno;

public class AlunoTest {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();

        aluno1.nome = "Rafael";
        aluno1.idade = 17;

        aluno1.exibirInformacoes();
    }
}
