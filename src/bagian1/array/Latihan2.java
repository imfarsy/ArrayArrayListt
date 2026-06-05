package bagian1.array;

public class Latihan2 {
    public static void main(String[] args) {
        int[] nilai = {80, 75, 90, 60, 85};

        //for biasa, pakai ini kalo butuh tau posisi (indeks) elemenny
        //i mulai dari 0, terus naik 1 sampai hbs (i < nilai.length)
        System.out.println("-- Menggunakan for --");
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Indeks " + i + " = " + nilai[i]);
        }

        //for-each, lebih simpel, cocok kalo cuma mau baca isiny satu'
        //untuk setiap n di dalam nilai, lakukan kaya dibwh
        System.out.println("-- Menggunakan for-each --");
        int total = 0;
        for (int n : nilai) {
            total += n; //tambahin n ke total, sama kayak total = total + n
        }

        //cast ke double dlu biar hasilny ada koma, bukan dibulatkn
        double rata = (double) total / nilai.length;
        System.out.println("Total     : " + total);
        System.out.println("Rata-rata : " + rata);
    }
}

