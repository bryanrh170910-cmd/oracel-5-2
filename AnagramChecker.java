package anagram;

import java.util.Arrays;

public class AnagramChecker {
    private String firstText;
    private String secondText;

    public AnagramChecker(String firstText, String secondText) {
        this.firstText = firstText;
        this.secondText = secondText;
    }

    public String getFirstText() {
        return firstText;
    }

    public void setFirstText(String firstText) {
        this.firstText = firstText;
    }

    public String getSecondText() {
        return secondText;
    }

    public void setSecondText(String secondText) {
        this.secondText = secondText;
    }

    // Menghapus spasi dan tanda baca serta menyeragamkan ke huruf kecil
    private String sanitize(String input) {
        if (input == null) {
            return "";
        }
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    // Memeriksa apakah kedua string merupakan anagram satu sama lain
    public boolean isAnagram() {
        String cleanFirst = sanitize(firstText);
        String cleanSecond = sanitize(secondText);

        if (cleanFirst.length() != cleanSecond.length()) {
            return false;
        }

        char[] charsFirst = cleanFirst.toCharArray();
        char[] charsSecond = cleanSecond.toCharArray();

        Arrays.sort(charsFirst);
        Arrays.sort(charsSecond);

        return Arrays.equals(charsFirst, charsSecond);
    }
}
