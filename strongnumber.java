import java.util.Scanner;

public class strongnumber {

    public static boolean isStrong(int n) {
        if (n <= 0)
            return false;

        int[] fact = { 1, 1, 2, 3, 6, 24, 120, 720, 5040, 40320, 362880 };
        int sum = 0;
        int temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            sum += fact[digit];
            temp /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isStrong(n));
        sc.close();
    }
}
