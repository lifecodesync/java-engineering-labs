class BatchArray{
    public static void main(String[] args){
        long[] payments = {10_000L, 25_000L, 5_000L};
        long total = 0l;
        for (int i = 0; i < payments.length; i++){
            total = Math.addExact(total, payments[i]);
        }
        System.out.println("Fitsy Payment: " + payments[0]);
        System.out.println("total: " + total);
    }
}