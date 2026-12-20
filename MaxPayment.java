class MaxPayment{
    static long maxPayment(long [] payments){
        if (payments.length == 0){
            throw new IllegalArgumentException("Payments must not be empty");
        }
        long maxPayment = payments[0];
        for (int i=0; i < payments.length; i++ ){
        if (payments[i] > maxPayment){
            maxPayment = payments[i];
        }
        }
        return maxPayment;
    }
    public static void main(String[] args){
    long[] payments = {10_000L, 25_000L, 5_000L};
    long largest = maxPayment(payments);
    System.out.println("MaxPayment: " + largest);
    System.out.println(maxPayment(new long[]{})); 
    }
}
