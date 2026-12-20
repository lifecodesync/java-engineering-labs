import java.util.Scanner;
class PalindromeNumber{
    static boolean palindrome(long num){
        if (num < 0){
            return false;
        }
        long reverse = 0L;
        long original = num;
        while(num > 0){
            long digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return reverse == original;
    }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number: ");
            long number = sc.nextLong();
            boolean isPalindrome = palindrome(number);
            if(isPalindrome){
                System.out.println("Palindrome");
            }
            else{
                System.out.println("Not Palindrome");
            }
            sc.close();
        }
    }
