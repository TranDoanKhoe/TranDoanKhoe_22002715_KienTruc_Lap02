package products.victorian;
import products.Chair;

public class VictorianChair implements Chair {
    @Override
    public void sitOn() { System.out.println("Ghe Co dien: Hoang kim, vang ma cuc ky sang trong."); }
    @Override
    public boolean hasLegs() { return true; }
}