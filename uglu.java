import java.util.Scanner;

public class uglu {

    public static boolean isUgly(int n) {
        if (n <= 0)
            return false;

        int[] divisors = {2, 3, 5};

        for (int d : divisors) {
            while (n % d == 0) {
                n = n / d;
            }
        }

        return n == 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isUgly(num))
            System.out.println(num + " is an Ugly Number");
        else
            System.out.println(num + " is NOT an Ugly Number");

        sc.close();
    }
}