import java.util.Scanner;
public class tugas {

 public static void main(String[] args) {
    Scanner data = new Scanner (System.in);

    System.out.println("masukan nilai struktur data");
    double strukturData = data.nextDouble();

    System.out.println("masukan nilai pemrograman berorientasi objek");
    double PemrogramanBerorientasiObjek = data.nextDouble();

    System.out.println("masukan nilai basis data");
    double basisData = data.nextDouble();

    System.out.println("masukkan nilai algortimat dan pemrogramman");
    double algoritmaPemro = data.nextDouble();

    System.out.println("masukan nilai rekayasa perangkat lunak");
    double rpl = data.nextDouble();

    double rataRata = (strukturData + PemrogramanBerorientasiObjek + basisData + algoritmaPemro + rpl) / 5;
    double ipk = (rataRata/100)*4;

    String Predikat;
    if (ipk >= 3.75) {
        Predikat = "A (Sangat Baik)";
    } else if (ipk >= 3.50) {
        Predikat = "AB (Baik Sekali)";
    } else if (ipk >= 3.00) {
        Predikat = "B (Baik)";
    } else if (ipk >= 2.50) {
        Predikat = "BC (cukup)";
    } else {
        Predikat = "C (kurang)";
    }

    System.out.println("\n=== Hasil Penilaian ===");
    System.out.printf("Rata rata nilai: %.2f\n", rataRata);
    System.out.printf("IPK (sederhana): %.2f\n", ipk);
    System.out.println("Predikat: " + Predikat);

    if (Predikat.startsWith("A")) { // A atau AB
            System.out.println("\nAnda memenuhi syarat untuk mendaftar sebagai Asisten Dosen.");
            System.out.println("Pilih mata kuliah yang ingin diajukan:");
            System.out.println("1. Struktur Data");
            System.out.println("2. Pemrograman Berorientasi Objek");
            System.out.println("3. Basis Data");
            System.out.println("4. Algoritma dan Pemrograman");
            System.out.println("5. Rekayasa Perangkat Lunak");

            System.out.print("Masukkan pilihan (1-5): ");
            int pilihan = data.nextInt();
            double nilaiPilihan = 0;

            switch (pilihan) {
                case 1:
                    nilaiPilihan = strukturData;
                    break;
                case 2:
                    nilaiPilihan = PemrogramanBerorientasiObjek;
                    break;
                case 3:
                    nilaiPilihan = basisData;
                    break;
                case 4:
                    nilaiPilihan = algoritmaPemro;
                    break;
                case 5:
                    nilaiPilihan = rpl;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    data.close();
                    return;
            }

            if (nilaiPilihan >= 75) {
                System.out.println("Selamat! Anda eligible untuk menjadi Asisten Dosen pada mata kuliah yang dipilih.");
            } else {
                System.out.println("Maaf, nilai Anda pada mata kuliah tersebut belum memenuhi syarat (minimal 75).");
            }
        } else {
            System.out.println("\nMaaf, Anda belum memenuhi syarat untuk mendaftar sebagai Asisten Dosen.");
        }
        
        data.close();
}
} 