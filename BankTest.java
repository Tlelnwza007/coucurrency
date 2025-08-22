import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccout Tle = new BankAccout() ;
        ArrayList<Thread> T = new ArrayList<>() ;
        int num_depositor = 5 ; // คนฝาก
        int num_withdrawer = 5 ; // คนถอน
        int value = 100 ; // จน.เงิน สตางค์
        int rouund = 10000 ; // จน.รอบการทำงาน

        //คนฝาก
        for (int i = 0; i < num_depositor; i++) {
            Thread x = new Thread(new Depositor(Tle, value, rouund)) ;
            T.add(x) ;
        }
        //คนถอน
        for (int i = 0; i < num_withdrawer; i++) {
            Thread s = new Thread(new Withdrawer(Tle, value, rouund)) ;
            T.add(s) ;
        }

        //สั่งทำงาน
        for (Thread thread : T) {
            thread.start(); // เริ่มการทำงานของระบบ
        }

        //ทำงานจนเสร็จ
    try {
        for (Thread thread : T) {
            thread.join(); // รอให้ Thread ของคนฝากทำงานเสร็จ
        }
    } catch (Exception e) {
        System.out.println(e);
    }
    System.out.println("Expected balnce : "+(num_depositor-num_withdrawer)*value*rouund); 
    System.out.println("Final balance : "+Tle.getBalance());
    }
}
