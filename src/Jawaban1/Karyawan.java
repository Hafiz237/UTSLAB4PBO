package Jawaban1;

public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;

    // Constructor untuk inisialisasi objek
    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
    }

    // Getter dan Setter
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }
    public double getGaji() { return gaji; }

    public void setGaji(double gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %-5s | Nama: %-15s | Posisi: %-12s | Gaji: Rp%,.2f",
                id, nama, posisi, gaji);
    }
}
