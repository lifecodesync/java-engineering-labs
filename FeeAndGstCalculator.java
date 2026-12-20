import java.util.Scanner;
class FeeAndGstCalculator{
    static long fee(long grossPaise){
        if (grossPaise <= 0){
            throw new IllegalArgumentException("Negative grossPaise not allowed");
        }
        long platformFee = (grossPaise * 2 )/ 100;
        return (platformFee);
    }
    static long gst(long platformFee){
        long gst = (platformFee * 18)/100;
        return (gst);
    }
    static long netPayout(long grossPaise, long platformFee, long gst){
        if (grossPaise <= 0){
            throw new IllegalArgumentException("Cannot be negative or 0");
        }
        long netPayout = grossPaise - platformFee - gst;
        return (netPayout);
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter grossPaise: ");
        long grossPaise = sc.nextLong();
        long fee = fee(grossPaise);
        long gst = gst(fee);
        long payout = netPayout(grossPaise, fee, gst);
        System.out.println("Fee is: Rs" + fee);
        System.out.println("Gst is: Rs" + gst);
        System.out.println("Net Payout is: Rs" + payout);
        sc.close();
    }
}