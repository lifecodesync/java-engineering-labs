import java.util.Scanner;
class FibonacciSeries{
    static void fibonaciCount(long count){
        if (count <= 0){
            throw new IllegalArgumentException("Cannot be 0 or Negativre");
        }
        long a = 0L;
        long b = 1L;
        for(int i = 0; i < count; i++){
            System.out.println(a);
            long next = Math.addExact(a,b);
            a = b;
            b = next;
        }
    }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter count");
            long num = sc.nextLong();
            fibonaciCount(num);
            sc.close();
        }
}
