package products.modern;
import products.Chair;

public class ModernChair implements Chair {
    @Override
    public void sitOn() { System.out.println("Ghe Hien dai: Thoai mai, gon nhe va thanh pho."); }
    @Override
    public boolean hasLegs() { return true; }
}