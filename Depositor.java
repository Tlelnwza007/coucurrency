public class Depositor implements Runnable {
    BankAccout tmp ;
    long value ;
    int rouund ;

    public Depositor(BankAccout tmp, long value, int rouund){
        this.tmp = tmp ;
        this.value = value ;
        this.rouund = rouund ;
    }
    @Override
    public void run() {
        for (int i = 0; i < rouund ; i++) {
            tmp.deposit(value) ;
        }
    }
    
}
