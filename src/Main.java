import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj ilosc oczek (1-6)");
        int liczbaOczek = scanner.nextInt();

        Kosc kosc1 = new Kosc();
        Kosc kosc2 = new Kosc(liczbaOczek);

        System.out.println("Liczba Instancji kosci: "+Kosc.getLiczbaInstancjiKosci());

        System.out.println("Liczba Oczek: " + kosc1.getLiczbaOczek() + " - " + kosc1.wartoscKosci() + " Nazwa pliku " + kosc1.nazwyPlikow.get(kosc1.getIdZdjecia()));
        System.out.println("Liczba Oczek: " + kosc2.getLiczbaOczek() + " - " + kosc2.wartoscKosci() + " Nazwa pliku " + kosc2.nazwyPlikow.get(kosc2.getIdZdjecia()));

    }
}