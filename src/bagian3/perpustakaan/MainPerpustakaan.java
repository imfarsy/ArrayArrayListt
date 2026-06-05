package bagian3.perpustakaan;

//class ini hanya bertugas MENJALANKAN program
//class ini tdk perlu tau cara kerja di dlm Perpustakaan/Buku, cukup panggil methodnya aja
public class MainPerpustakaan {
    public static void main(String[] args) {

        //buat 1 objek Perpustakaan sebagai pengelola
        Perpustakaan perpus = new Perpustakaan();

        //buat objek Buku dan lngsng masukkan ke perpustakaan
        //new Buku("judul", "penulis", tahun), memanggil constructor Buku
        perpus.tambahBuku(new Buku("Laskar Pelangi",   "Andrea Hirata", 2005));
        perpus.tambahBuku(new Buku("Bumi Manusia",     "Pramoedya",     1980));
        perpus.tambahBuku(new Buku("Negeri 5 Menara",  "Ahmad Fuadi",   2009));
        perpus.tambahBuku(new Buku("Anak Semua Bangsa","Pramoedya",     1980));

        perpus.tampilkanKoleksi();
        System.out.println();

        perpus.pinjamBuku("Bumi Manusia");         //berhasil dipinjam
        perpus.pinjamBuku("Bumi Manusia");         //gagal, sedang dipinjam
        System.out.println();

        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
        System.out.println();

        perpus.kembalikanBuku("Bumi Manusia");    
        perpus.tampilkanKoleksi();
        System.out.println();

        perpus.cariPenulis("Pramoedya");        
    }
}