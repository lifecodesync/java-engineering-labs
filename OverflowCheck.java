class OverflowCheck{
    public static void main(String[] args){
        long balancePaise = 2_000_000_000L;
        long depositPaise = 1_000_000_000L;
        long total = balancePaise + depositPaise;
        System.out.println(total);
        System.out.println(Math.addExact(Long.MAX_VALUE, 1L));
    }
}