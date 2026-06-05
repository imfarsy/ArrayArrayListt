package tugas;

//Nama  : Muhammad Mahfudzal Farisy
//NPM   : 2410010493
//Kelas : 4A RE BJB

public class MainTugas {
    public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Berbasis Objek 1",
            "Algoritma dan Struktur Data",
            "Basis Data"
        };

        System.out.println("== Mata Kuliah Semester Ini ==");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Muhammad Mahfudzal Farisy",  "2410010493", 89.0));
        kelas.tambahMahasiswa(new Mahasiswa("Hilman Akhyar",  "2410010987", 55.0));
        kelas.tambahMahasiswa(new Mahasiswa("Enru Rizky", "2410010567", 77.5));
        kelas.tambahMahasiswa(new Mahasiswa("Randy Bergas",  "2410010298", 90.0));
        kelas.tambahMahasiswa(new Mahasiswa("M Aditya Saputra",    "2410010343", 49.0));

        kelas.tampilkanSemua();
        System.out.println();

        System.out.println(">> Menambahkan mahasiswa baru...");
        kelas.tambahMahasiswa(new Mahasiswa("Ariel Saputra", "2410010732", 80.0));
        System.out.println(">> Jumlah data terbaru: " + kelas.jumlahMahasiswa() + " mahasiswa");
        System.out.println();

        kelas.tampilkanSemua();
    }
}