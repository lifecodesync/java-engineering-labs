import java.util.Scanner;
class InputAndMethod{
    static long totalPaise(long amount, long fee){
        if(amount < 0 || fee < 0){
            throw new IllegalArgumentException("negative amount or fees not allowed");
        }
    long total = Math.addExact(amount, fee);
    return total;
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the amount: ");
    long amount = sc.nextLong();
    System.out.println("Enter fee: ");
    long fee = sc.nextLong();
    long total = totalPaise(amount, fee);
    System.out.println("Total Amount: "+ total);
    sc.close();
    }
}