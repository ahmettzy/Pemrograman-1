//package Tugas;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class TugasP3 {
    public static void main(String[] args) throws IOException {

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan nama: ");
        String nama = input.readLine();

        System.out.print("Masukkan umur: ");
        int umur = Integer.parseInt(input.readLine());

        int tahunLahir = 2026 - umur;

        System.out.println("Halo " + nama);
        System.out.println("Perkiraan tahun lahir: " + tahunLahir);
    }
}