package primeiraAula;

public class Exercicio3 {
    public static void main(String[] args) {
        double numeroParaCasting = 3999930.9991939;
        int numeroConvertido = (int) (numeroParaCasting);
        System.out.println("Número antes do casting: "+numeroParaCasting);
        System.out.println("Número depois do casting: "+numeroConvertido);
    }
}
