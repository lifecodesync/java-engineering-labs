import java.util.Scanner;
class SafeDivide{
    static long averagePaise(long totalPaise, long count){
        if(totalPaise < 0 || count <= 0){
            throw new IllegalArgumentException("Cant be 0 or negative");
        }
        long averagePaise = totalPaise/count;
        return averagePaise;
    }
    static long leftOver(long totalPaise, long count){
        long remainder = totalPaise%count;
        return remainder;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total paise: ");
        long total = sc.nextLong();
        System.out.println("Enter count ");
        long count = sc.nextLong();
        long average = averagePaise(total, count);
        long leftOver = leftOver(total, count);
        System.out.println("Average: " + average + " Remainder: " + leftOver);
        sc.close();
    }
}