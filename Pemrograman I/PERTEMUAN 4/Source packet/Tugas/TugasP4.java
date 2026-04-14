//package Tugas;

public class TugasP4 {
    public static void main(String[] args) {
        double makanan = 20000;
        double transportasi = 10000;
        double belanja = 50000;


        double total = makanan + transportasi + belanja;

        double persenMakanan = (makanan / total) * 100;
        double persenTransportasi = (transportasi / total) * 100;
        double persenBelanja = (belanja / total) * 100;

        System.out.println("Total Pengeluaran: " + total);
        System.out.println("Total = " + total);
        System.out.println("Makan = " + persenMakanan + "%");
        System.out.println("Transportasi = " + persenTransportasi + "%");
        System.out.println("Belanja = " + persenBelanja + "%");
    }    
}
