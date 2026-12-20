import java.util.Scanner;
class LeapYear{
    static boolean isleapYear(int year){
    return (year % 400 == 0 || year % 4 == 0 && year % 100 != 0);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year: ");
        int year = sc.nextInt();
        boolean isLeapyear = isleapYear(year);
        if(isLeapyear){
            System.out.println("Leap year");
        }
        else{
            System.out.println("not leap year");
        }
        sc.close();
    }
}