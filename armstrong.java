import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int temp = n;

        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        temp = n;
        int sum = 0;

        while (temp > 0) {
            int dig = temp % 10;
            int power = 1;
            for (int i = 1; i <= count; i++) {
                power = power * dig;
            }
            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println("ArmstrongNumber");
        } else {
            System.out.println("Not");
        }
    }
}
