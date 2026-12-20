import java.util.Scanner;
class SimpleInterestPaise{
    static long calculateInterest(long principalPaise, long percent, long years){
        if(principalPaise < 0 || percent < 0 || years < 0){
            throw new IllegalArgumentException("Negative not allowed");
        }
        long percentage = Math.multiplyExact(principalPaise, percent);
        long interest = (Math.multiplyExact(percentage,years)) / 100;
        return interest;
    }
    static long finalAmount(long principalPaise, long interest){
        long finalAmount = Math.addExact(principalPaise, interest);
        return finalAmount;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Principal Amount: ");
        long principalPaise = sc.nextLong();
        System.out.println("Enter Percent");
        long percent = sc.nextLong();
        System.out.println("Enter year");
        long years = sc.nextLong();
        long interest = calculateInterest(principalPaise, percent, years);
        long amount = finalAmount(principalPaise, interest);
        System.out.println("Interest: " + interest);
        System.out.println("Amount: "+ amount);
        sc.close();
    }
}