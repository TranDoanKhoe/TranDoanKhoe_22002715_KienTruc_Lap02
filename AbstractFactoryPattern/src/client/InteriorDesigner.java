package client;
import factories.FurnitureFactory;
import products.*;

public class InteriorDesigner {
    private Chair chair;
    private Sofa sofa;
    private CoffeeTable table;

    // Client works only with Interface, doesn't care about concrete class implementation
    public InteriorDesigner(FurnitureFactory factory) {
        this.chair = factory.createChair();
        this.sofa = factory.createSofa();
        this.table = factory.createCoffeeTable();
    }

    public void decorate() {
        System.out.println(">>> Trang tri noi that bat dau <<<");
        chair.sitOn();
        sofa.lieOn();
        table.putCoffee();
        System.out.println(">>> Trang tri hoan tat >>>\n");
    }
}