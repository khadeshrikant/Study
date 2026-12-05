import java.util.Scanner;

public class postivenegzero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("Postive");
        } else if (n < 0) {
            System.out.print("Negative");
        } else if (n == 0) {
            System.out.println("Zero");
        } else {
            System.out.println("Invalid");
        }
    }
}