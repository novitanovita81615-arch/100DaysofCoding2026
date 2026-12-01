import java.util.Scanner;

public class day91 {

    static int kali(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int hasil = kali(a, b);

        System.out.println("Hasil: " + hasil);
    }
}