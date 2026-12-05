import java.util.Scanner;

public class validtriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        if (n > 0 && n1 > 0 && n2 > 0 && n + n1 > n2 && n1 + n2 > n && n + n2 > n1) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}
