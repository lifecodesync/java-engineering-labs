class SumPositive{
    static long sumValidPayments(long[] amounts){
        long sum = 0L;
        
            for (int i =0; i < amounts.length; i++){
                if (amounts[i] > 0){
                 sum += amounts[i];
            }

        } 
        return sum;
        
    }
    public static void main(String[] args){
        long[] amounts = {500L, -200L, 1_500L, 0L, 3_000L};
        long sumPositive = sumValidPayments(amounts);
        System.out.println(sumPositive);
    }
}