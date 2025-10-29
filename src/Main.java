import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] liczby = new int[10];

        for (int i = 0; i < liczby.length; i++) {
            liczby[i] = random.nextInt(100);
        }

        wyswietlISuma(liczby);
    }

    public static void wyswietlISuma(int[] liczby) {
        int suma = 0;

        for (int i = 0; i < liczby.length; i++) {
            suma += liczby[i];
            System.out.print(liczby[i] + " ");
        }

        System.out.println("\n" + suma);
    }
}
