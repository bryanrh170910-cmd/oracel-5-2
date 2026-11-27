package decoder;

import java.util.Scanner;

public class MessageDecoderDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MessageDecoder decoder = new MessageDecoder(10);

        System.out.println("Masukkan 10 angka kode rahasia satu per satu:");

        // Meminta input hingga terkumpul 10 angka yang valid
        while (decoder.getValidCount() < decoder.getTargetLength()) {
            System.out.print("Angka ke-" + (decoder.getValidCount() + 1) + ": ");
            if (scanner.hasNextInt()) {
                int code = scanner.nextInt();
                if (!decoder.decodeDigit(code)) {
                    System.out.println("Angka belum terpecahkan. Silakan masukkan angka baru.");
                }
            } else {
                System.out.println("Input harus berupa angka. Silakan masukkan angka baru.");
                scanner.next();
            }
        }

        System.out.println("Pesan yang diuraikan: " + decoder.getDecodedMessage());
        scanner.close();
    }
}
