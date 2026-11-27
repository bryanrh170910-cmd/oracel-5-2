# Java Fundamentals 5-2: Control Statement

Dokumentasi penyelesaian latihan modul Oracle Academy Java Fundamentals 5-2: Control Statement.

## Struktur Direktori

```text
oracle-java-5-2-control-statement/
├── README.md
└── src/
    ├── decoder/
    │   ├── MessageDecoder.java
    │   └── MessageDecoderDriver.java
    ├── spacesearch/
    │   ├── SpaceSearcher.java
    │   └── SpaceSearcherDriver.java
    ├── dayprinter/
    │   ├── YearDayPrinter.java
    │   └── YearDayPrinterDriver.java
    └── anagram/
        ├── AnagramChecker.java
        └── AnagramCheckerDriver.java
```

---

## Bagian 1: Kosakata

| Istilah | Definisi |
| :--- | :--- |
| `do-while loop` | Sebuah post-test loop yang dieksekusi sebanyak jumlah yang tidak diketahui hingga suatu kondisi terpenuhi, tetapi selalu dieksekusi untuk pertama kalinya. |
| `for loop` | Sebuah pre-test loop yang menggunakan iterator untuk melacak berapa kali sebuah loop akan dieksekusi. |
| `continue` | Sebuah kata kunci yang digunakan untuk melewatkan kode yang tersisa dalam sebuah loop dan mengembalikan kontrol program ke awal loop untuk dieksekusi kembali. |
| `while loop` | Sebuah pre-test loop yang dieksekusi sebanyak jumlah yang tidak diketahui hingga suatu kondisi terpenuhi. |
| `break` | Sebuah kata kunci yang digunakan untuk menghentikan eksekusi loop sebelum kondisi loop terpenuhi. |

---

## Bagian 2: Jawaban Pertanyaan Teori dan Konseptual

### 1. Pengurai Pesan Rahasia (Secret Message Decoder)
Program meminta pengguna memasukkan 10 angka valid secara bertahap menggunakan perulangan `for`. Setiap angka dipetakan ke huruf tertentu (`1=D`, `2=W`, `3=E`, `4=L`, `5=H`, `6=O`, `7=R`). Apabila pengguna memasukkan angka di luar rentang yang telah terpecahkan, program menampilkan pemberitahuan dan meminta angka baru tanpa menghitung input tersebut sebagai bagian dari 10 karakter valid.

Hasil pengujian dengan urutan input `5 3 4 4 6 2 6 7 4 1` menghasilkan output:
```text
HELLOWORLD
```

### 2. Pencarian Karakter Spasi (`break` vs `continue`)
* **Kata kunci yang digunakan:** `break`
* **Alasan menggunakan `break`:** Pencarian bertujuan menemukan kemunculan karakter spasi pertama saja. Ketika spasi pertama ditemukan, eksekusi `while loop` harus langsung dihentikan agar program tidak membuang waktu memeriksa sisa karakter di belakangnya.
* **Alasan tidak menggunakan `continue`:** Kata kunci `continue` hanya melewati sisa perintah pada iterasi saat ini dan langsung melanjutkan perulangan ke indeks karakter berikutnya. Jika `continue` digunakan, loop akan tetap berjalan menelusuri seluruh string sampai akhir meskipun spasi pertama sudah ditemukan.

### 3. Mencetak Hari dalam Setahun (Non-Kabisat)
* **Apakah jumlah iterasi diketahui sebelumnya?** Ya, jumlah perulangan dapat diketahui secara pasti sebelum program dijalankan, yaitu sebanyak 365 kali (karena tahun bukan tahun kabisat).
* **Jenis loop yang tepat:** `for loop`
* **Alasan:** `for loop` dirancang untuk perulangan yang memiliki batas jumlah iterasi yang sudah jelas dan terukur menggunakan variabel penghitung (iterator) dari hari ke-1 hingga hari ke-365.

### 4. Pengecek Anagram
Program membersihkan kedua string masukan dari spasi dan tanda baca serta menyeragamkan seluruh huruf menjadi huruf kecil (lowercase). Setelah itu, karakter pada masing-masing string diurutkan secara alfabetis dan dibandingkan. Jika susunan karakter setelah diurutkan identik, kedua string tersebut merupakan anagram.

---

## Panduan Kompilasi dan Eksekusi

Buka terminal pada direktori root proyek, buat folder output `bin`, lalu jalankan perintah berikut untuk mengompilasi seluruh file sumber:

```bash
mkdir -p bin
javac -d bin src/decoder/*.java src/spacesearch/*.java src/dayprinter/*.java src/anagram/*.java
```

Jalankan masing-masing program driver menggunakan perintah berikut:

1. **Soal 1 - Pengurai Pesan Rahasia**
   ```bash
   java -cp bin decoder.MessageDecoderDriver
   ```

2. **Soal 2 - Pencarian Karakter Spasi**
   ```bash
   java -cp bin spacesearch.SpaceSearcherDriver
   ```

3. **Soal 3 - Pencetak Hari dalam Setahun**
   ```bash
   java -cp bin dayprinter.YearDayPrinterDriver
   ```

4. **Soal 4 - Pengecek Anagram**
   ```bash
   java -cp bin anagram.AnagramCheckerDriver
   ```
