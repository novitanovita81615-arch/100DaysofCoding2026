import java.util.Scanner;

public class day96 {

    static int luas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("input panjang sisi: ");
        int sisi = sc.nextInt();

        int hasil = luas(sisi);

        System.out.println("luas persegi: " + hasil);
    }
}