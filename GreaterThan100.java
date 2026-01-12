import java.util.Scanner;
public class GreaterThan100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 100) {
            System.out.println("greater than 100");
        } else if (num < 100) {
            System.out.println("lesser than 100");
        } else {
            System.out.println("Zero");
        }
}
}