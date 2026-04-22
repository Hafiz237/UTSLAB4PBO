package Jawaban1;

import java.util.ArrayList;
import java.util.List;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // Menambah karyawan dengan cek duplikat ID
    public boolean tambahKaryawan(Karyawan k) {
        for (Karyawan existing : daftarKaryawan) {
            if (existing.getId().equals(k.getId())) return false;
        }
        daftarKaryawan.add(k);
        return true;
    }

    // Mencari karyawan berdasarkan ID
    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equalsIgnoreCase(id)) return k;
        }
        return null;
    }

    public void hapusKaryawan(String id) {
        Karyawan k = cariKaryawan(id);
        if (k != null) daftarKaryawan.remove(k);
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Data karyawan masih kosong.");
        } else {
            for (Karyawan k : daftarKaryawan) System.out.println(k);
        }
    }
}
