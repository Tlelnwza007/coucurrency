public class Withdrawer implements Runnable {
    BankAccout tmp ;
    long value ;
    int rouund ;
    public Withdrawer(BankAccout tmp, long value, int rouund) {
        this.tmp = tmp ;
        this.value = value ;
        this.rouund = rouund ;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < rouund ; i++) {
            tmp.withdraw(value);
        }
    }
}
