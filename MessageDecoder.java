package decoder;

public class MessageDecoder {
    private StringBuilder decodedMessage;
    private int validCount;
    private final int targetLength;

    // Constructor untuk menginisialisasi panjang target pesan rahasia
    public MessageDecoder(int targetLength) {
        this.targetLength = targetLength;
        this.decodedMessage = new StringBuilder();
        this.validCount = 0;
    }

    public int getTargetLength() {
        return targetLength;
    }

    public int getValidCount() {
        return validCount;
    }

    public String getDecodedMessage() {
        return decodedMessage.toString();
    }

    // Menerjemahkan kode angka menjadi huruf; mengembalikan false jika kode belum terpecahkan
    public boolean decodeDigit(int code) {
        char letter;
        switch (code) {
            case 1:
                letter = 'D';
                break;
            case 2:
                letter = 'W';
                break;
            case 3:
                letter = 'E';
                break;
            case 4:
                letter = 'L';
                break;
            case 5:
                letter = 'H';
                break;
            case 6:
                letter = 'O';
                break;
            case 7:
                letter = 'R';
                break;
            default:
                return false;
        }
        decodedMessage.append(letter);
        validCount++;
        return true;
    }
}
