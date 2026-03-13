package products.victorian;
import products.Sofa;

public class VictorianSofa implements Sofa {
    @Override
    public void lieOn() { System.out.println("Sofa Co dien: Diem tho goc, gay ap luc."); }
    @Override
    public boolean isComfortable() { return false; }
}