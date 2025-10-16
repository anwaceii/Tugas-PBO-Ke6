package Pertemuan7;

import java.util.Scanner;

public class AnakAyamTurun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah anak ayam: ");
        int n = input.nextInt();

        for (int i = n; i >= 1; i--) {
            if (i > 1) {
                System.out.println("Anak ayam turun " + i + ", mati satu tinggal " + (i - 1));
            } else {
                System.out.println("Anak ayam turun 1, mati satu habis sudah.");
            }
        }
    }
}
