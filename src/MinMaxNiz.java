/*Tekst zadatka
• Napišite Java program koji će omogućiti korisniku unos niza (polja) cijelih brojeva.
• Program treba pronaći i ispisati najmanji i najveći broj u nizu.*/


import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/*public class MinMaxNiz {
    public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);
        System.out.println("Koliko brojeva želite unijeti? ");
        int brojeva = sc.nextInt();

        int[] niz = new int[brojeva];

        System.out.println("Unesite " + brojeva + " brojeva: ");

        for (int i = 0; i < brojeva; i++) {
            System.out.println("Broj " + (i + 1) + ": ");
            niz[i] = sc.nextInt();

        }
        int najmanji = niz[0];
        int najveci = niz[0];
        for (int i = 0; i < brojeva; i++) {
            if (niz[i] < najmanji) {
                najmanji = niz[i];
            }
            if (niz[i] > najveci) {
                najveci = niz[i];
            }
        }
            System.out.println("Uneseni niz: ");
            for (int i = 0; i < brojeva; i++) {
                System.out.print(niz[i] + " ");
            }
            System.out.println("\nNajmanji broj: " + najmanji);
            System.out.println("Najveći broj: " + najveci);

        sc.close();
        }

    }
*/

public class MinMaxNiz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Unesite cijele brojeve (za kraj unesite -1):");

        while (true) {
            int num = scanner.nextInt();
            if (num == -1) {
                break;
            }
            numbers.add(num);
        }

        if (numbers.isEmpty()) {
            System.out.println("Niste unijeli niti jedan broj.");
            return;
        }

        int minNumber = Collections.min(numbers);
        int maxNumber = Collections.max(numbers);

        System.out.printf("Najmanji element je: %d, a najveći je %d", minNumber, maxNumber);

    }
}

