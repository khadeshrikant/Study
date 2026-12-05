import java.util.Scanner;

public class sumnnatural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum += i;
        }

        int mult = 1;

        for (int i = 1; i < n; i++) {
            mult *= i;
        }

        System.out.println(sum);
        System.out.println(mult);
    }
}
