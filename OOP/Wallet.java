class Wallet{
    private Money balance;
    Wallet(Money initialBalance){
        if(initialBalance == null){
            throw new IllegalArgumentException("REJECTED");
        }
        this.balance = initialBalance;
    }
    Money getBalance(){
        return balance;
    }
    void deposit(Money amount){
        this.balance = this.balance.add(amount);
    }
    void withdraw(Money amount){
        this.balance = this.balance.subtract(amount);
    }
    public static void main(String[] args){
        Wallet w = new Wallet(new Money(100000L, "INR"));
        w.deposit(new Money(50000L, "INR"));
        System.out.println(w.getBalance().getPaise());
    }
}