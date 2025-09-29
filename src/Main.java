import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        // wylosuj 10 liczb z zakresu od 1 do 20
        Random random = new Random();
        int [] tablicaLiczbLosowych = new int[10];
        for (int i = 0; i < tablicaLiczbLosowych.length; i++) {
            tablicaLiczbLosowych[i] = random.nextInt(20) + 1;
        }
        // wypisz zawartość tablicy
        System.out.println("Wylosowana tablica: ");
        for (int element:tablicaLiczbLosowych) {
            System.out.print(element + ", ");
        }
    }
}