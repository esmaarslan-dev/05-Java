import java.util.Scanner;

// Ogrenci model sinifimiz (kapsulleme ve is mantigi burada)
class Ogrenci
{
    private String adSoyad;
    private double vize;
    private double finalNotu;
    private int devamsizlik;

    // Kurucu Metot (Constructor)
    public Ogrenci(String adSoyad, double vize, double finalNotu, int devamsizlik){
        this.adSoyad = adSoyad;
        this.vize = vize;
        this.finalNotu = finalNotu;
        this.devamsizlik = devamsizlik;

    }

    public double ortalamaHesapla() {
        return (this.vize * 0.40) + (this.finalNotu * 0.60);
    }

    public String durumBelirle(){
        if (this.devamsizlik > 10){
            return "Devamsizliktan Kaldi";
        }
    

    double ort = ortalamaHesapla();
    if (ort >= 50.0){
        return "Sinifi Gecti";
    }else{
        return "Ortalamadan Kaldi";
    }
}

public void karneYazdir(){
    System.out.println("\n--- OGRENCİ KARNE OZETİ ---");
    System.out.println("Ad Soyad     : " + this.adSoyad);
    System.out.println("Devamsizlik  : " + this.devamsizlik + " gun");
    System.out.printf("Ortalama      : %.2f\n", ortalamaHesapla());
    System.out.println("Son Durum  : " + durumBelirle());
   }
} 

public class OgrenciNotSistemi {
    public static void main(String[] args) {
        Scanner tarayici = new Scanner(System.in);

        System.out.print("Ogrenci Ad Soyad: ");
        String ad = tarayici.nextLine();

        System.out.print("Vize Notu: ");
        double vize = tarayici.nextDouble();

        System.out.print("Final Notu: ");
        double finalNotu = tarayici.nextDouble();

        System.out.print("Devamsizlik Gunu: ");
        int devamsizlik = tarayici.nextInt();

        Ogrenci ogr = new Ogrenci(ad, vize, finalNotu, devamsizlik);

        ogr.karneYazdir();
        tarayici.close();
    }
}
