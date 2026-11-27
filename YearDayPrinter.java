package dayprinter;

public class YearDayPrinter {
    private int totalDays;
    private String[] daysOfWeek;

    // Constructor mengatur 365 hari (non-kabisat) dan urutan nama hari dalam seminggu
    public YearDayPrinter() {
        this.totalDays = 365;
        this.daysOfWeek = new String[]{
            "Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
        };
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        this.totalDays = totalDays;
    }

    // Mencetak nama hari untuk setiap hari dalam satu tahun menggunakan for loop
    public void printAllDays() {
        for (int day = 1; day <= totalDays; day++) {
            String dayName = daysOfWeek[(day - 1) % daysOfWeek.length];
            System.out.println("Hari ke-" + day + ": " + dayName);
        }
    }
}
