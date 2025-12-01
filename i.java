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
     public IPStudent(String name,String address){
            super(name,address);
    }
}
class test{
    public static void main(String[] args) {
        IPStudent ip=new IPStudent("tanaka","東京都");
        ip.work();
    }
}