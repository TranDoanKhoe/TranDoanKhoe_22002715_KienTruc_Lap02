import client.InteriorDesigner;
import factories.*;

public class Main {
    public static void main(String[] args) {
        // 1. Setup room with Modern style
        System.out.println("PHONG KHACH THEO PHONG CACH HIEN DAI:");
        FurnitureFactory modernFactory = new ModernFurnitureFactory();
        InteriorDesigner room1 = new InteriorDesigner(modernFactory);
        room1.decorate();

        // 2. Setup room with Victorian style
        System.out.println("PHONG KHACH THEO PHONG CACH CO DIEN:");
        FurnitureFactory victorianFactory = new VictorianFurnitureFactory();
        InteriorDesigner room2 = new InteriorDesigner(victorianFactory);
        room2.decorate();
    }
}