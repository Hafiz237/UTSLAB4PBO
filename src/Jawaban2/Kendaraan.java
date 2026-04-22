package Jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    // Overloading 1: Input manual jam
    public void hitungDurasi(int jam) {
        this.durasi = jam;
    }

    // Overloading 2: Input jam masuk dan keluar
    public void hitungDurasi(int masuk, int keluar) {
        this.durasi = keluar - masuk;
    }

    public double hitungTotalBiaya() {
        int biayaPerJam = 0;
        if (jenis.equalsIgnoreCase("motor")) biayaPerJam = 2000;
        else if (jenis.equalsIgnoreCase("mobil")) biayaPerJam = 5000;
        else if (jenis.equalsIgnoreCase("truk")) biayaPerJam = 10000;

        double total = durasi * biayaPerJam;
        // Diskon 10% jika parkir lebih dari 5 jam
        if (durasi > 5) total *= 0.9;

        return total;
    }

    public String getJenis() { return jenis; }
    public int getDurasi() { return durasi; }
}
