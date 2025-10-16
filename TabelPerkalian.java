package Pertemuan7;

import java.util.Scanner;

public class TabelPerkalian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n (maksimal 10): ");
        int n = input.nextInt();

        if (n > 10) {
            System.out.println("Nilai n tidak boleh lebih dari 10!");
            return;
        }

        System.out.println("\nTabel Perkalian " + n + " x " + n + ":\n");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}

