package segundaAula.domain;

public class Carro {
    public String modelo;
    public String cor;
    public int ano;

    public void exibriFichaTecnica(){
        System.out.println("Modelo do carro: "+modelo);
        System.out.println("Cor do carro: "+cor);
        System.out.println("Ano do carro: "+ano);
    }
    public int calcularIdade(){
        return 2026 - ano;
    }
}
