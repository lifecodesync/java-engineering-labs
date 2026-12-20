class ReverseDigit{
    static long reverseNumber(long n){
        if (n < 0 ){
            throw new IllegalArgumentException("Numbers equal to zero or lesser than 0 are not allowed");
        }
         long reverse = 0L;
        while (n > 0){
        
            long digit = n % 10;
        reverse = reverse * 10 + digit;
        n = n/10;
        }
        return reverse;
    }
    public static void main(String[] args){
        long n = reverseNumber(12345L);
        System.out.println(n);
    }
}