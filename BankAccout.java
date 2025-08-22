public class BankAccout {
    private long balance ;

    public synchronized void deposit(long amount){
        balance += amount ;
    }

    public synchronized void withdraw(long amount){
        if(balance >= amount)
            balance -= amount ;
    }

    public long getBalance(){
        return this.balance ;
    }
}

// amount คือ เงินที่จะฝาก / ถอน
// balance คือ เงินที่ฝากแล้ว / ถอน