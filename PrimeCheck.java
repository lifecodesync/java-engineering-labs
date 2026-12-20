import java.util.Scanner;
class PrimeCheck{
    static boolean isPrime(long num){
     if (num <= 1){
        return false;
     }
     for (int i = 2; i < num; i++){
        if(num % i == 0){
            return false;
        }
     }
     return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        long number = sc.nextLong();
        boolean isPrime = isPrime(number);
        if(isPrime){
            System.out.println("is prime");
        }
        else{
            System.out.println("not prime");
        }
        sc.close();
}
}