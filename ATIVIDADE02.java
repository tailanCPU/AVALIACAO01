package AVALIAÇAO01;

public class ATIVIDADE02 {
    public static void main(String[] args) {
        System.out.println("E essa é a Atividade02");
        System.out.println("Conversão de Temperatura");
        // Informe uma temperatura em graus Celcius;
        System.out.println("________________________________________________________________");

        double celcius= 25;
        // Fazendo a Conversão de temperatura;

        double fahrenhut= (celcius * 9 / 5) + 32;
        double kelvin= (celcius + 273.15);


        System.out.println("Temperatura em Celcius:" + celcius + " °C");
        System.out.println("Temperatura em fahrenheit: " + fahrenhut + " °F");
        System.out.println("Temperatura em kelvin:" + kelvin + " K");

    }
}
