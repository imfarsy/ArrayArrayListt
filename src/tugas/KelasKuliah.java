package tugas;

import java.util.ArrayList;

public class KelasKuliah {

    private ArrayList<Mahasiswa> daftar = new ArrayList<>();
    
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftar.add(mhs);
    }

    public double hitungRataRata() {
        if (daftar.isEmpty()) return 0;
        double total = 0;
        for (Mahasiswa m : daftar) total += m.getNilai();
        return total / daftar.size();
    }

    public int jumlahLulus() {
        int lulus = 0;
        for (Mahasiswa m : daftar) {
            if (m.lulus()) lulus++;
        }
        return lulus;
    }

    public void tampilkanSemua() {
        System.out.println("== Daftar Nilai Mahasiswa ==");
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).info());
        }

        System.out.printf("Rata-rata    : %.2f%n", hitungRataRata());
        System.out.println("Jumlah lulus : " + jumlahLulus() + " mahasiswa");
    }

    public int jumlahMahasiswa() {
        return daftar.size();
    }
}