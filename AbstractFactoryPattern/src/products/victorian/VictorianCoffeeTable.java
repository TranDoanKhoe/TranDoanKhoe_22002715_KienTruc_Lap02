package products.victorian;
import products.CoffeeTable;

public class VictorianCoffeeTable implements CoffeeTable {
    @Override
    public void putCoffee() { System.out.println("Ban Co dien: Nang nhu da, rau lan tam lung."); }
    @Override
    public String getSize() { return "120x120cm"; }
}