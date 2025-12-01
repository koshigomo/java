class Student{
    protected String name;
    protected int money;
    public Student(String name,int money){
        this.name=name;
        this.money=money;
    }
    public void show(){
        System.out.println(name+"\t"+money);
    }
}
class IPStudent extends Student{

    public IPStudent(String name, int money) {
        super(name, money);
        //TODO Auto-generated constructor stub
    }

}
class WEBStudent extends Student{
    public WEBStudent(String name,int money){
        super(name,money);
    }
    public void design(int money){
        this.money+=money;
    }
}
class Test{
    public static void main(String[] args) {
        
    }
}