import java.util.Scanner;
class CountDigits{
    static long count(long num){
      if (num < 0){
        throw new IllegalArgumentException("Negatives not Allowed");
      }
      if(num == 0){
        return 1;
      }
      long count = 0L;
      while(num > 0 ){
        long digits = num % 10;
        count += 1;
        num = num/10;
      }
      return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        long number = sc.nextLong();
        long countofDigits = count(number);
        System.out.println("Count of Digits: "+ countofDigits);
        sc.close();
    }
}