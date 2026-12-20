class Factorial{
    static long factorial(int n){
        long result = 1L;
        for (int i = 1; i <= n; i++){
            result = Math.multiplyExact(result,i);
        }
        if (n < 0) {
        throw new IllegalArgumentException("n must be >= 0, got: " + n);
       }
        return result;
    }
    public static void main(String[] args){
       long result = factorial(-6);
       System.out.println("Factorial of 5 is: "+ result);
    }
}