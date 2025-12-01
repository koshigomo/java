class Student{
    private String _name;
    private String _address;

    public Student(String name,String address){
        _name = name;
        _address = address;
    }
    public String getName(){
        return _name;
    }
    public String getAddress(){
        return _address;
    }
    public void work(){
        System.out.println("仕事をします");
    }
}
class IPStudent extends Student{
    String _class;
    public IPStudent(String name, String address,String _class){
        super(name, address);
        System.out.println(_class+"の"+address+"在住、"+name+"です");
    }
}
class test{
    public static void main(String[] args) {
        IPStudent s= new IPStudent("呉石", "吉祥寺", "情報処理科");
    }
}