import java.util.Scanner;
public class day94 {
    static void cetak(String nama, int jumlah) {
        for (int i = 1; i <= jumlah; i++) {
            System.out.println("Halo, " + nama);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukkan nama : ");
        String n = sc.nextLine();
        System.out.print("jumlah cetak : ");
        int j = sc.nextInt();
        cetak(n, j);
    }
}
