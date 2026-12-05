import java.util.Scanner;

public class quadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        if (n1 > 0 && n2 > 0) {
            System.out.println("First Quadrant");
        } else if (n1 < 0 && n2 > 0) {
            System.out.println("Second Quadrant");
        } else if (n1 > 0 && n2 < 0) {
            System.out.println("third quadrant");
        } else if (n1 < 0 && n2 < 0) {
            System.out.println("fourth quadrant");
        } else if (n1 == 0 && n2 == 0) {
            System.out.println("Origin");
        } else {
            System.out.println("Not valid");
        }
    }
}
