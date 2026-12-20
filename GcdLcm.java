import java.util.Scanner;
class GcdLcm{
    static long gcd(long a, long b){
        if( a <= 0 || b <= 0){
            throw new IllegalArgumentException("Cant be zro or negative");
        }
        while(b != 0){
        long remainder = a % b;
        a = b;
        b = remainder;
        }
        return a;
    }
    static long lcm(long a, long b, long gcd){
        return Math.multiplyExact(a/gcd, b);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter a");
        long a = sc.nextLong();
        System.out.println("Enter b");
        long b = sc.nextLong();
        long gcd = gcd( a,  b);
        long lcm = lcm(a,  b, gcd);
        System.out.println("GCD" + gcd);
        System.out.println("LCM"+ lcm);
        sc.close();
    }

}