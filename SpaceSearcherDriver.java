package spacesearch;

import java.util.Scanner;

public class SpaceSearcherDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan sebuah string: ");
        String inputText = scanner.nextLine();

        SpaceSearcher searcher = new SpaceSearcher(inputText);
        int spaceIndex = searcher.findFirstSpaceIndex();

        if (spaceIndex != -1) {
            System.out.println("Karakter spasi pertama ditemukan pada indeks: " + spaceIndex);
        } else {
            System.out.println("Tidak ditemukan karakter spasi dalam string.");
        }

        scanner.close();
    }
}
