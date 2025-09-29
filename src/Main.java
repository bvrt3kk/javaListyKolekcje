import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        // wylosuj 10 liczb z zakresu od 1 do 20
        int[] tablicaLiczbLosowych = wylosujTablice(10, 1, 20);
        // wypisz zawartość tablicy
        wypisz(tablicaLiczbLosowych);
        System.out.println();
        // wylosuj 10 liczb bez powtórzeń z zakresu 1 do 20
        // KOLEKCJE
        // List -> ArrayList
        // Set -> HashSet
        // Map -> HashMap
        // w kolekcjach tylko typy złożone
        int liczba1 = 0; // typ prosty nie ma własnych metod
        Integer liczba2 = 0; // typ złożony z wielkiej litery ma metody
        ArrayList<Integer> wylosowaneLiczby = wylosujLiczbyDoListy(10, 0, 20);
        wypisz(wylosowaneLiczby);
        System.out.println();

        // wylosuj liczby do zbioru
        HashSet<Integer> zbiorLosowychLiczb = wylosujLiczbyDoZbioru(10, 0, 20);
        wypisz(zbiorLosowychLiczb);
        System.out.println();

        // wstaw liczby z klawiatury
        ArrayList<Integer> listaLiczbZKlawiatury = wstawZKlawiatury(6);
        wypisz(listaLiczbZKlawiatury);

    }

    private static void wypisz(int[] tablicaDoWypisania) {
        System.out.println("Wylosowana tablica:");
        for (int element : tablicaDoWypisania) {
            System.out.print(element + " ");
        }
    }

    private static void wypisz(ArrayList<Integer> listaDoWypisania) {
        System.out.println("Wylosowana lista:");
        for (int i = 0; i < listaDoWypisania.size(); i++) {
            System.out.print(listaDoWypisania.get(i) + " ");
        }
    }
    private static void wypisz(HashSet<Integer> zbior){
        System.out.println("Wylosowany zbiór:");
        for (int elementZbioru:zbior) {
            System.out.print(elementZbioru + " ");
        }
    }

    private static int[] wylosujTablice(int ileLiczb, int poczatekZakresu, int koniecZakresu) {
        Random random = new Random();
        int[] tablicaLiczbLosowych = new int[ileLiczb];
        // w talicy zarówno typy proste jak i złożone
        // rozmiar tablicy musi być zdefiniowany przed użyciem i nie może się potem zmieniać
        for (int i = 0; i < tablicaLiczbLosowych.length; i++) {
            tablicaLiczbLosowych[i] = random.nextInt(poczatekZakresu, koniecZakresu) + 1;
        }
        return tablicaLiczbLosowych;
    }

    private static ArrayList<Integer> wylosujLiczbyDoListy(int ileLiczb, int poczatekZakresu, int koniecZakresu) {
        ArrayList<Integer> wylosowanaLista = new ArrayList<>(); // nie znam rozmiaru listy
        // lista może mieć zmieniany rozmiar w trakcie działania
        Random random = new Random();
        int liczba;
        for (int i = 0; i < ileLiczb; i++) {
            // losowanie bez powtórzeń
            liczba = random.nextInt(poczatekZakresu, koniecZakresu) + 1;
            wylosowanaLista.add(random.nextInt(poczatekZakresu, koniecZakresu) + 1);
            while (wylosowanaLista.contains(liczba)) {
                liczba = random.nextInt(poczatekZakresu, koniecZakresu) + 1;
            }
        }
        return wylosowanaLista;
    }
    private static HashSet<Integer> wylosujLiczbyDoZbioru(int ileLiczb, int poczatekZakresu, int koniecZakresu){
        HashSet<Integer> zbiorLiczbLosowych = new HashSet<>();
        Random random = new Random();
        while(zbiorLiczbLosowych.size() < ileLiczb) {
            zbiorLiczbLosowych.add(random.nextInt(poczatekZakresu, koniecZakresu) + 1);
        }
        return zbiorLiczbLosowych;
    }
    private static ArrayList<Integer> wstawZKlawiatury(int ileliczb){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> wstawioneLiczby = new ArrayList();
        for (int i = 0; i < ileliczb; i++) {
            System.out.println("Podaj liczbę");
            wstawioneLiczby.add(scanner.nextInt());
        }
        return wstawioneLiczby;
    }
}