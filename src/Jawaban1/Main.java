package Jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Perusahaan corp = new Perusahaan();
            Scanner input = new Scanner(System.in);
            int pilihan;

            //tampilan awal program(memilih fitur)
            do {
                System.out.println("\n=== SISTEM MANAJEMEN KARYAWAN ===");
                System.out.println("1. Tambah Karyawan");
                System.out.println("2. Hapus Karyawan");
                System.out.println("3. Ubah Posisi");
                System.out.println("4. Ubah Gaji");
                System.out.println("5. Tampilkan Semua Karyawan");
                System.out.println("6. Keluar");
                System.out.print("Masukkan pilihan: ");
                pilihan = input.nextInt();
                input.nextLine(); // Membersihkan buffer

                //fitur tambah karyawan
                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan ID: "); String id = input.nextLine();
                        System.out.print("Masukkan Nama: "); String nama = input.nextLine();
                        System.out.print("Masukkan Posisi: "); String posisi = input.nextLine();
                        System.out.print("Masukkan Gaji: "); double gaji = input.nextDouble();

                        if (gaji < 0) {
                            System.out.println("Gagal: Gaji tidak boleh negatif.");
                        } else if (corp.tambahKaryawan(new Karyawan(id, nama, posisi, gaji))) {
                            System.out.println("Karyawan berhasil ditambahkan.");
                        } else {
                            System.out.println("Gagal: ID sudah ada!");
                        }
                        break;

                        //fitur hapus karyawan
                    case 2:
                        System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                        String idHapus = input.nextLine();
                        if (corp.cariKaryawan(idHapus) != null) {
                            corp.hapusKaryawan(idHapus);
                            System.out.println("Karyawan berhasil dihapus.");
                        } else {
                            System.out.println("Gagal: ID tidak ditemukan.");
                        }
                        break;

                        //fitur ubah posisi karyawan
                    case 3:
                        System.out.print("Masukkan ID: "); String idPos = input.nextLine();
                        Karyawan kP = corp.cariKaryawan(idPos);
                        if (kP != null) {
                            System.out.print("Masukkan Posisi Baru: ");
                            kP.setPosisi(input.nextLine());
                            System.out.println("Posisi berhasil diubah.");
                        } else {
                            System.out.println("ID tidak ditemukan.");
                        }
                        break;

                        //fitur ubah gaji karyawan
                    case 4:
                        System.out.print("Masukkan ID: "); String idGaji = input.nextLine();
                        Karyawan kG = corp.cariKaryawan(idGaji);
                        if (kG != null) {
                            System.out.print("Masukkan Gaji Baru: ");
                            double gBaru = input.nextDouble();
                            if (gBaru >= 0) {
                                kG.setGaji(gBaru);
                                System.out.println("Gaji berhasil diubah.");
                            } else {
                                System.out.println("Gaji tidak boleh negatif.");
                            }
                        } else {
                            System.out.println("ID tidak ditemukan.");
                        }
                        break;

                        //fitur tampilkan daftar semua karyawan
                    case 5:
                        corp.tampilkanSemua();
                        break;

                        //jika ingin keluar dan menghentikan program
                    case 6:
                        System.out.println("Keluar dari program...");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 6);

            input.close();
        }
}
