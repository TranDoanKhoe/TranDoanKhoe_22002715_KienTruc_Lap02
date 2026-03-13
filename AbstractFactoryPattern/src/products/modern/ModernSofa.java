package products.modern;
import products.Sofa;

public class ModernSofa implements Sofa {
    @Override
    public void lieOn() { System.out.println("Sofa Hien dai: Cac tui khi, mau trang sach"); }
    @Override
    public boolean isComfortable() { return true; }
}