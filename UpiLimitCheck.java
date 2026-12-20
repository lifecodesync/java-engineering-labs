import java.util.Scanner;
class UpiLimitCheck{
    static boolean isValidUpiAmount(long amountPaise){
        if(amountPaise >= 100 && amountPaise <= 10_000_000){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount: ");
        long amount = sc.nextLong();
        boolean isValid = isValidUpiAmount(amount);
        if(isValid){
            System.out.println("Valid");
        }
        else{
            System.out.println("INVALID");
        }
        sc.close();
    }
}