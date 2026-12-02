package Kitchen.Model;

public class DineInCounter extends Counter{
    public DineInCounter(String[] items,DaySales sales) {
        super("Online",items,sales);
    }

    public int extraCharge(){
        return 40;
    }
}