import java.util.Scanner;
class CurrencyFormatter{
    static String formatToRupees(long totalPaise){
        if(totalPaise < 0){
            throw new IllegalArgumentException("Negatives not Allowed");
        }
        long amount = totalPaise / 100;
        long paise = totalPaise % 100;
        if(paise < 10){
            return ("Rs. " + amount + ".0" + paise);
        } else {
        return ("Rs. " + amount + "." + paise);
    }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Amount: ");
        long amountPaise = sc.nextLong();
        String amount = formatToRupees(amountPaise);
        System.out.println("Amount: " + amount);
        sc.close();
    }
}