import java.util.Scanner;

public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("\nMasukkan nama: ");
        String nama = input.nextLine();

        System.out.println("Halo " + nama + ", Selamat datang!");
        System.out.println("=== KALKULATOR SEDERHANA ===");

        boolean program = true;
        do {
            float angka1, angka2, hasil;

            System.out.println("\nPilih operasi");
            System.out.println("1. Pertambahan (+)");
            System.out.println("2. Pengurangan (-)");
            System.out.println("3. Perkalian (X)");
            System.out.println("4. Pembagian (%)");
            System.out.println("0. [Keluar]");
            System.out.print("Input: ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 0: // Keluar
                    System.out.println("Program selesai, terima kasih.");
                    program = false;
                    break;

                case 1: // Tambah
                    System.out.print("Masukkan angka pertama : ");
                    angka1 = input.nextFloat();

                    System.out.print("Masukkan angka kedua   : ");
                    angka2 = input.nextFloat();

                    hasil = angka1 + angka2;
                    System.out.println("HASIL: " + hasil);
                    break;

                case 2: // Kurang
                    System.out.print("Masukkan angka pertama : ");
                    angka1 = input.nextFloat();

                    System.out.print("Masukkan angka kedua   : ");
                    angka2 = input.nextFloat();

                    hasil = angka1 - angka2;
                    System.out.println("HASIL: " + hasil);
                    break;

                case 3: // Kali
                    System.out.print("Masukkan angka pertama : ");
                    angka1 = input.nextFloat();

                    System.out.print("Masukkan angka kedua   : ");
                    angka2 = input.nextFloat();

                    hasil = angka1 * angka2;
                    System.out.println("HASIL: " + hasil);
                    break;

                case 4: // Bagi
                    System.out.print("Masukkan angka pertama : ");
                    angka1 = input.nextFloat();

                    System.out.print("Masukkan angka kedua   : ");
                    angka2 = input.nextFloat();

                    if (angka2 != 0) {
                        hasil = angka1 / angka2;
                        System.out.println("HASIL: " + hasil);
                    } else {
                        System.out.println("Angka kedua tidak boleh nol!");
                    }
                    break;

                default:
                    System.out.println("Input tidak valid!");
            }
        } while (program);

        input.close();
    }
}