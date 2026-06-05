package bagian1.array;

public class Latihan1 {
   public static void main(String[] args) {

        //bkn kotak bernama nilai yg isinya 5 angka dan isi setiap kotak dari 0-4
        int[] nilai = new int[5];
        nilai[0] = 80;
        nilai[1] = 75;
        nilai[2] = 90;
        nilai[3] = 60;
        nilai[4] = 85;

        //cara lain,langsung isi semua sekaligus wktu bikin arraynya dan lebih ringkas (cocok kalo datany sdh diket dari aewal
        String[] nama = {"Andi", "Budi", "Citra"};

        //ambil isi kotak (mulai dari 0, bkn 1)
        System.out.println("Nilai pertama : " + nilai[0]);

        //ambil isi kotak ke2
        System.out.println("Nilai ketiga  : " + nilai[2]);

        //ambil nama di posisi ke1
        System.out.println("Mahasiswa ke-2: " + nama[1]);   // Budi

        //.length, properti bawaan array untuk tau jumlah elemenny biisa juga untk hitung jumlah karakterny
        System.out.println("Jumlah nilai  : " + nilai.length);
    }
}
