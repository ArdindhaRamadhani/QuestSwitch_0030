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

    
 }   
} 