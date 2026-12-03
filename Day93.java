import java.util.Scanner;

public class day93 {

    static void cetak(String nama) {
        System.out.println("Halo, " + nama);
        System.out.println("Hari ini sudah di day93!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama : ");
        String nama = sc.nextLine();

        cetak(nama);
    }
}