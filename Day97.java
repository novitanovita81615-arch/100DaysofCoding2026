import java.util.Scanner;

public class day97 {

    static int faktorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("masukkan angka : ");
        int angka = sc.nextInt();

        System.out.println("Hasil : " + faktorial(angka));
    }
}
