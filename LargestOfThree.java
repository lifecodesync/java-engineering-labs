import java.util.Scanner;
class LargestOfThree{
    static long largest(long a, long b, long c){
      long max = a;
      if (b > max){
        max = b;
      }
      if (c > max){
        max = c;
      }
      return max;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A: ");
        long a = sc.nextLong();
        System.out.println("Enter B: ");
        long b = sc.nextLong();
        System.out.println("Enter C: ");
        long c = sc.nextLong();
        long max = largest(a, b, c); 
        System.out.println("largest: "+max);
        sc.close();
    }
}