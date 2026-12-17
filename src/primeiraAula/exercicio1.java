package primeiraAula;

public class exercicio1 {
    public static void main(String[] args) {
        double temperaturaEmCelsius = 30.4;
        double temperaturaCelsiusParaFahrenheit = (temperaturaEmCelsius * 1.8 ) + 32;

        String mensagem = String.format("%.2fºC é igual a %.2fºF", temperaturaEmCelsius, temperaturaCelsiusParaFahrenheit);

        System.out.println(mensagem);

        int temperaturaEmFahrenheitInteira = (int) (temperaturaCelsiusParaFahrenheit);
        System.out.println("A temperatura em Fahrenheit é: "+ temperaturaEmFahrenheitInteira);
    }
}
