class Product{
    static int countmeth;
    int id;
    String name;
    int price;
    int zaiko;
    int uriage;
    Product(int i,String n,int p,int z){
        id = i;
        name=n;
        price=p;
        zaiko=z;
    }
    void showAll(){
        System.out.println(id+name+price+zaiko);
        countmeth++;
    }
    int sell(int kosu){
        zaiko=kosu;
        uriage+=price*kosu;
        countmeth++;
        return price*kosu;
    }
    int getZaiko(){
        countmeth++;
        return zaiko;
    }
    int getUriage(){
        countmeth++;
        return uriage;
    }
}
class Sample{
    public static void main(String[] args) {
        Product pro=new Product(1,"PC950",40000,30);
        pro.showAll();
        int d=pro.sell(2);
        System.out.println("代金"+d);
        d=pro.sell(4);
        System.out.println("代金"+d);
        int x=pro.getZaiko();
        System.out.println("在庫"+x);
        int y=pro.getUriage();
        System.out.println("売上"+y);
        
        System.out.println("処理回数"+Product.countmeth);
    }
}