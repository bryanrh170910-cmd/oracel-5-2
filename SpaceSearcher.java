package spacesearch;

public class SpaceSearcher {
    private String text;

    public SpaceSearcher(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // Mencari indeks spasi pertama menggunakan while loop dan berhenti segera dengan break
    public int findFirstSpaceIndex() {
        int index = 0;
        int foundIndex = -1;

        while (index < text.length()) {
            if (text.charAt(index) == ' ') {
                foundIndex = index;
                break; // Menghentikan loop segera setelah karakter spasi pertama ditemukan
            }
            index++;
        }

        return foundIndex;
    }
}
