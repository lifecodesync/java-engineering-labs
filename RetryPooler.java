class RetryPooler{
    public static void main(String [] args){
        // int attempt =1;
        // while(attempt <= 3){
        //     System.out.println("Checking bank status, attempt: " + attempt);
        //     attempt += 1;
        for (int attempt = 1; attempt<= 3; attempt++){
            System.out.println("Attempt: " + attempt);
            if (attempt == 2){
                System.out.println("CAPTURED! Stopping retries.");
                break;
            }
        }
    }
}