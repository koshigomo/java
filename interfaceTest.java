class Student{
    private String _name;
    private String _address;
    public Student (String n,String a){
        _name = n;
        _address = a;
    }
}
class Product{
    private String _name;
    private int _price;
    public Product(String n,int p){
        _name = n;
        _price = p;
    }
}
class Sales{
    private int _sale;
    private int _count;
    public void addSale(int s){
        _sale = s;
    }
    public void addCount(int c){
        _count+=c;
    }
}