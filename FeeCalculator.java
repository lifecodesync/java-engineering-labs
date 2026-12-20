class FeeCalculator{
    static long calculateNetPaise(long grossPaise, long feePaise){
        return Math.subtractExact(grossPaise, feePaise);
    }
    public static void main(String[] args){
        long payout1 = calculateNetPaise(100_000L, 2_000L);
        long payout2 = calculateNetPaise(50_000,1_000);
        System.out.println("Payout1: "+payout1);
        System.out.println("Payout2: "+payout2);
    }
}