import java.util.Scanner;

public class DosenDemo18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dosen18[] arrayOfDosen = new Dosen18[3];

        for(int i = 0; i < 3; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i+1));
            System.out.print("Kode          : ");
            String kode = sc.nextLine();
            System.out.print("Nama          : ");
            String nama = sc.nextLine();
            System.out.print("Jenis Kelamin : ");
            String jk = sc.nextLine();
            System.out.print("Usia          : ");
            int usia = Integer.parseInt(sc.nextLine());
            System.out.println("-------------------------------------");
            
            arrayOfDosen[i] = new Dosen18(kode, nama, jk.equalsIgnoreCase("Pria"), usia);
        }
        
        System.out.println("\n=== DATA DOSEN (FOREACH) ===");
        int idx = 1;
        for (Dosen18 d : arrayOfDosen) {
            System.out.println("Data Dosen ke-" + idx);
            System.out.println("Nama          : " + d.nama);
            System.out.println("Jenis Kelamin : " + (d.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("-------------------------------------");
            idx++;
        }

        System.out.println("\n=== ANALISIS DATA DOSEN ===");
        DataDosen18.dataSemuaDosen(arrayOfDosen);
        DataDosen18.jumlahDosenPerJenisKelamin(arrayOfDosen);
        DataDosen18.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        DataDosen18.infoDosenPalingTua(arrayOfDosen);
        DataDosen18.infoDosenPalingMuda(arrayOfDosen);
    }
}