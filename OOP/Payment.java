class Payment{
    private final long amount;
    Payment(long amount){
        if (amount < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
    this.amount = amount;
    }
    long getAmount(){
        return amount;
    }

void show(){
    System.out.println("Amount: "+ amount);
}
public static void main(String[] args){
    Payment p1 = new Payment(500);
    p1.show();
    System.out.println(p1.getAmount());
    Payment p2 = new Payment(1200);
    p2.show();
}
}