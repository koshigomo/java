abstract class Student{ //サプライア
    private String _name;
    private String _address;

    public Student(String name,String address){
        _name=name;
        _address=address;
    }

    public String getName(){
        return _name;
    }
    public String getAddress(){
        return _address;
    }

    public abstract void work();
}
class IPStudent extends Student{ //サプライア
    public IPStudent(String name,String address){
        super(name, address);
    }

    public void work(){
        System.out.println("プログラムを作成します");
    }
}

class WEBStudent extends Student{ //サプライア
    public WEBStudent(String name,String address){
        super(name, address);
    }
    public void work(){
        System.out.println("WEBサイトのデザインを行います");
    }
}
public class  StudentTest{ //クライアント
    public static void main(String[] args) {
        IPStudent ip = new IPStudent("tanaka", "東京都");
        WEBStudent web = new WEBStudent("suzukoi", "埼玉県");

        execute(ip);
        execute(web);
    }
    public static void execute(Student s){
        s.work();
    }
}