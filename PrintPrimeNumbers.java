import java.util.Scanner;

class PrintPrimeNumbers {
    static boolean isPrime(long num) {
        if (num <= 1) {
            return false;
        }
        for (long i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void printPrime(long start, long end) {
        if (start > end) {
            throw new IllegalArgumentException("Start cannot be greater than end");
        }
        for (long i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Start Number: ");
        long start = sc.nextLong();
        System.out.println("Enter End Number: ");
        long end = sc.nextLong();

        printPrime(start, end);
        sc.close();
    }
}