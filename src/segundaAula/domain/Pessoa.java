package segundaAula.domain;

public class Pessoa {
    public String nome;
    public int idade;
    public char sexo;

    public void saudar(){
        System.out.println("Olá, mundo!");
    }
    public void imprimirInformacoes(){
        System.out.println("Meu nome é "+nome+", tenho "+idade+" anos e sou do sexo: "+sexo);
    }
}
