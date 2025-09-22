import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //wypisz wszystkie liczby dwucyfrowe parzyste
        System.out.println("Liczby dwucyfrowe parzyste");
        for (int i = 10; i <  100; i++) {
if (i % 2 == 0){
    System.out.println(i);
}

        }

        // zapytaj uzytkownika ile chce gwiazdek i tyle mu napisz "*"

        Scanner scanner = new  Scanner(System.in);
        System.out.println("Ile chcesz gwiazd? no powiedz");
        int liczbaGwiazdek = scanner.nextInt();
        for (int i = 0; i < liczbaGwiazdek; i++) {
            System.out.println("*");
        }
        System.out.println();

        // popros uzytkownika o zero i wczytuj liczby tak dlugo az bedzie zero

        int liczbaWpisana;
        do {
            System.out.println("Podaj zero");
            liczbaWpisana = scanner.nextInt();
        }while(liczbaWpisana != 0);

        //oblicz sume wszystkich liczb od a do b
        //a i b wczytane z klawiatury

        int sumaLiczb = 0;
        System.out.println("Podaj pierwsza liczbe");
        int a = scanner.nextInt();
        System.out.println("Podaj druga liczbe");
        int b = scanner.nextInt();

        for (int i = a; i <=b ; i++){
            sumaLiczb+=i;
        }

        System.out.println("suma liczb wynosi" + sumaLiczb);
    int wynik = suma(2, 6)
    }

private static int suma(int a, int b){
        return a+b;
}

private static void wypiszLiczb


}
