import java.util.Scanner;

public class JumlahDeretBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Jumlah siswa : ");
        int jumlahSiswa = input.nextInt();
        int temp = 0;
        int nilai;

        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.println("Masukkan Nilai Siswa ke-" + i + " : ");
            nilai = input.nextInt();
            temp += nilai;
        }

        System.out.println("Rata-rata Nilai Siswa adalah : " + (temp / jumlahSiswa));
    
    }
}
