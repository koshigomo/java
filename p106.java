class Product{
    private String _name;
    private int _price;

    public Product(String name,int price){
        _name=name;
        _price=price;
    }
    public String getName(){
        return _name;
    }
    public int getPrice(){
        return _price;
    }
    public void work(){
        System.out.println("機能を実行します");
    }
}
class PrinterProduct extends Product{
    public PrinterProduct(String name,int price){
        super(name, price);
    }
    public void work(){
        System.out.println("印刷します");
    }
}
class CameraProduct extends Product{
    public CameraProduct(String name,int price){
        super(name,price);
    }
    public void work(){
        System.out.println("撮影します");
    }
}
class ex{
    public void doProduct(Product p){
        p.work();
    }
}
class Test{
    public static void main(String[] args) {
        PrinterProduct p1=new PrinterProduct("AAA",10000 );
        CameraProduct p2=new CameraProduct("BBB", 5000);
        ex e=new ex();
        e.doProduct(p1);
        e.doProduct(p2);
    }
}