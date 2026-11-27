package anagram;

import java.util.Scanner;

public class AnagramCheckerDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan kata atau frasa pertama: ");
        String first = scanner.nextLine();

        System.out.print("Masukkan kata atau frasa kedua: ");
        String second = scanner.nextLine();

        AnagramChecker checker = new AnagramChecker(first, second);

        if (checker.isAnagram()) {
            System.out.println(""" + first + "" adalah anagram dari "" + second + "".");
        } else {
            System.out.println(""" + first + "" bukan anagram dari "" + second + "".");
        }

        scanner.close();
    }
}
