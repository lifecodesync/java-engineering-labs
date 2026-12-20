// class PaymentValidator{
//     public static void main(String[] args){
//         long amountPaise = 15_000_000L;
//         boolean hasBalance = true;
//         if (amountPaise <=0 ){
//             System.out.println("REJECTED: Invalid Amount");
//         }
//         else if (amountPaise > 10_000_000L){
//             System.out.println("REJECTED: Exceeds UPI limit");
//         }
//         else if(!hasBalance){
//             System.out.println("REJECTED: Insufficient Fund");
//         }
//         else{
//             System.out.println("APPROVED");
//         }
//     }
// }

class PaymentValidator {
    public static void main(String[] args) {
        long amountPaise = 2_000_000L; // Rs 20,000 (one-time)
        boolean hasBalance = true;
        boolean isRecurring = true;
        boolean extraAuth = false;

        if (amountPaise <= 0) {
            System.out.println("REJECTED: Invalid amount");
        } else if (amountPaise > 10_000_000L) {
            System.out.println("REJECTED: Exceeds UPI limit");
        } else if (!hasBalance) {
            System.out.println("REJECTED: Insufficient funds");
        } else if (isRecurring && amountPaise > 1_500_000L && !extraAuth) {
            System.out.println("REJECTED: Extra auth required");
        } else {
            System.out.println("APPROVED");
        }
    }
}