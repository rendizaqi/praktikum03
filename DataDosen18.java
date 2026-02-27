public class DataDosen18 {
    
    public static void dataSemuaDosen(Dosen18[] arrayOfDosen) {
        int i = 1;
        for (Dosen18 d : arrayOfDosen) {
            System.out.println("Data Dosen ke-" + i);
            System.out.println("Kode          : " + d.kode);
            System.out.println("Nama          : " + d.nama);
            System.out.println("Jenis Kelamin : " + (d.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("Usia          : " + d.usia);
            System.out.println("-------------------------------------");
            i++;
        }
    }

    public static void jumlahDosenPerJenisKelamin(Dosen18[] arrayOfDosen) {
        int pria = 0, wanita = 0;
        for (Dosen18 d : arrayOfDosen) {
            if (d.jenisKelamin) pria++;
            else wanita++;
        }
        System.out.println("Dosen Pria   : " + pria);
        System.out.println("Dosen Wanita : " + wanita);
    }

    public static void rerataUsiaDosenPerJenisKelamin(Dosen18[] arrayOfDosen) {
        int tPria = 0, cPria = 0, tWanita = 0, cWanita = 0;
        for (Dosen18 d : arrayOfDosen) {
            if (d.jenisKelamin) { tPria += d.usia; cPria++; }
            else { tWanita += d.usia; cWanita++; }
        }
        System.out.println("Rata-rata Usia Pria   : " + (cPria > 0 ? (double)tPria/cPria : 0));
        System.out.println("Rata-rata Usia Wanita : " + (cWanita > 0 ? (double)tWanita/cWanita : 0));
    }

    public static void infoDosenPalingTua(Dosen18[] arrayOfDosen) {
        Dosen18 tua = arrayOfDosen[0];
        for (Dosen18 d : arrayOfDosen) {
            if (d.usia > tua.usia) tua = d;
        }
        System.out.println("Dosen Paling Tua: " + tua.nama);
    }

    public static void infoDosenPalingMuda(Dosen18[] arrayOfDosen) {
        Dosen18 muda = arrayOfDosen[0];
        for (Dosen18 d : arrayOfDosen) {
            if (d.usia < muda.usia) muda = d;
        }
        System.out.println("Dosen Paling Muda: " + muda.nama);
    }
}