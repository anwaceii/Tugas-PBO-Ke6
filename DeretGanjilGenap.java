package Pertemuan7;

public class DeretGanjilGenap {
    public static void main(String[] args) {
        System.out.println("Bilangan Genap 0–20:");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");
        }

        System.out.println("\n\nBilangan Ganjil 0–20:");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 != 0)
                System.out.print(i + " ");
        }
    }
}
