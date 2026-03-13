package products.modern;
import products.CoffeeTable;

public class ModernCoffeeTable implements CoffeeTable {
    @Override
    public void putCoffee() { System.out.println("Ban Hien dai: Kinh sach trong suot, chi tiet nho gon."); }
    @Override
    public String getSize() { return "80x80cm"; }
}