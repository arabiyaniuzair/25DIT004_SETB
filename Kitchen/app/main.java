package Kitchen.app;

import Kitchen.Model.Counter;
import Kitchen.Model.DaySales;
import Kitchen.Model.DineInCounter;
import Kitchen.Model.OnlineCounter;

public class main{
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();

        String[] dineInItems={"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems={"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters={
            new DineInCounter(dineInItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads=new Thread[counters.length];

        for (int i=0;i<counters.length;i++){
            threads[i]=new Thread(counters[i],counters[i].getName());
            threads[i].start();
        }

        for (int i=0;i<threads.length;i++){
            threads[i].join();
        }

        int rejectedTotal=0;

        System.out.println("---- Day summary ----");

        for (int i = 0; i<counters.length; i++) {
            System.out.println(counters[i].getName()+": "+counters[i].getBills() + " bill(s), "+counters[i].getRejected()+" rejected, Rs. "+counters[i].getAmount());

            rejectedTotal+=counters[i].getRejected();
        }

        for (int i=0;i<counters.length;i++) {
            threads[i]=new Thread(counters[i],counters[i].getName());
            threads[i].start();
        }

        for (int i=0;i<threads.length;i++){
            threads[i].join();
        }



        System.out.println("---- Day summary ----");

        for (int i=0;i<counters.length; i++) {
            System.out.println(counters[i].getName()+": "
                    + counters[i].getBills()+" bill(s), "
                    + counters[i].getRejected()+" rejected, Rs. "
                    + counters[i].getAmount());

            rejectedTotal+=counters[i].getRejected();
        }

        System.out.println("Total bills: "+sales.getBillCount());
        System.out.println("Rejected: "+rejectedTotal);
        System.out.println("Day total: Rs. "+sales.getTotal());
    }
}

 

