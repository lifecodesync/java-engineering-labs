import java.util.Scanner;

class EvenOrOddPayment {
    static boolean isEven(long num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        long num = sc.nextLong();

        boolean even = isEven(num);
        if (even) {
            System.out.println("EVEN");
        } else {
            System.out.println("ODD");
        }

        sc.close();
    }
}