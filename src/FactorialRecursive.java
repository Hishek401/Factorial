
import java.util.Scanner;

public class FactorialRecursive {

    // Recursive function to compute factorial
    public static long factorial(long n) {
        if (n == 0 || n == 1) {
            return 1;   // Base case
        } else {
            return n * factorial(n - 1);   // Recursive call
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();

        if (num < 0) {
            System.out.println("Factorial of negative numbers is not defined.");
        } else {
            long result = factorial(num);
            System.out.println("Factorial of " + num + " = " + result);
        }
    }
}
