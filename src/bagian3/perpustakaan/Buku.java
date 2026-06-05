package bagian3.perpustakaan;

//class buat "cetakan" / blueprint untuk satu objek buku dan setiap buku punya judul, penulis, tahun terbit, dan status pinjam

public class Buku {

    //private, hanya bisa diakses dari dlm class ini sendiri
    //jadi class lain harus pakai method getter untuk baca datanya
    private String  judul;
    private String  penulis;
    private int     tahunTerbit;
    private boolean dipinjam;

    //constructor, otomatis dipanggil wktu bikin objek baru (new Buku(...))
    //tugasnya: isi atribut dgn nilai yg dikirim
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul       = judul;       //this.judul = punya si objek
        this.penulis     = penulis;     //judul (tanpa this) = parameter
        this.tahunTerbit = tahunTerbit;
        this.dipinjam    = false;       //buku baru otomatis blm dipinjam
    }

    //getter, pintu keluar untk baca atribut dari luar class
    public String  getJudul()       { return judul; }
    public String  getPenulis()     { return penulis; }
    public int     getTahunTerbit() { return tahunTerbit; }
    public boolean isDipinjam()     { return dipinjam; }

    //setter, satu'nya cara ubah status pinjam dari luar
    public void setDipinjam(boolean dipinjam) {
        this.dipinjam = dipinjam;
    }

    //method info(), buat tampilkan ringkasan buku dlm satu baris teks
    public String info() {
        String status = dipinjam ? "Dipinjam" : "Tersedia"; //ternary operator
        return judul + " oleh " + penulis + " (" + tahunTerbit + ") [" + status + "]";
    }
}

