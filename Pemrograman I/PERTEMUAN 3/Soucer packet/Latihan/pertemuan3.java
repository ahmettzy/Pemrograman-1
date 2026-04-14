//package Latihan;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class pertemuan3 {
    public static void main(String[] args) throws IOException {

        // Membuat objek BufferedReader
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));

        String nama = "";

        // Menampilkan pesan ke user
        System.out.print("Masukkan nama Anda: ");

        // Membaca input dari keyboard
        nama = dataIn.readLine();

        // Menampilkan hasil input
        System.out.println("Halo " + nama + "!");
    }
}