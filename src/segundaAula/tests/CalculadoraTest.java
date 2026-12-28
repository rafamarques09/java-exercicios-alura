package segundaAula.tests;

import segundaAula.domain.Calculadora;

public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        calculadora.numero = 55;
        System.out.println(calculadora.dobrarNumero());
    }
}
