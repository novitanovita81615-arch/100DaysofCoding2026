
import java.util.Scanner;

public class day99 {

    static boolean prima(int n, int pembagi) {
        if (n < 2) {
            return false;
        }

        if (pembagi == n) {
            return true;
        }

        if (n % pembagi == 0) {
            return false;
        }

        return prima(n, pembagi + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("masukkan batas n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (prima(i, 2)) {
                System.out.print(i + " ");
            }
        }
    }
}
