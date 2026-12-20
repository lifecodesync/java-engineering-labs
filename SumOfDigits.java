import java.util.Scanner;
class SumOfDigits{
    static long integer(long nums){
        if (nums < 0){
            throw new IllegalArgumentException("Cannot be Negative");
        }
        long sum = 0L;
        while(nums > 0){
           long digits = nums % 10;
            sum += digits;
            nums = nums/10;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        long number = sc.nextLong();
        long sum = integer(number);
        System.out.println(sum);
        sc.close();
    }
}