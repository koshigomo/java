abstract class Product{ //サプライア
    private String _name;
    private int _price;

    public Product(String name,int price){
        _name = name;
        _price = price;
    }
    public String getName(){
        return _name;
    }
    public int getPrice(){
        return _price; 
    }
    public abstract void work();
}
class PrinterProduct extends Product{ //サプライア
    public PrinterProduct(String name,int price){
        super(name,price);
    }
    public void work(){
        System.out.println("印刷します");
    }
}

class CameraProduct extends Product{ //サプライア
    public CameraProduct(String name,int price){
        super(name,price);
    }
    public void work(){
        System.out.println("撮影します");
    }
}

class Executer{ //クライアント
    public void doProduct(Product p){
        p.work();
    }
}
public class ProductTest{ //クライアント
    public static void main(String[] args) {
        PrinterProduct p1 =new PrinterProduct("AAA", 15000);
        CameraProduct p2 = new CameraProduct("BBB", 30000);
        Executer e = new Executer();
        e.doProduct(p1);
        e.doProduct(p2);
    }
}