package Pertemuan7;

public class DeretPrima {
    public static void main(String[] args) {
        System.out.println("Bilangan Prima 0-20:");
        for (int i = 2; i <= 20; i++) {
            boolean prima = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(i + " ");
            }
        }

        System.out.println("\n\nBilangan Bukan Prima 0-20:");
        for (int i = 0; i <= 20; i++) {
            if (i < 2) {
                System.out.print(i + " ");
                continue;
            }
            boolean prima = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (!prima) {
                System.out.print(i + " ");
            }
        }
    }
}
