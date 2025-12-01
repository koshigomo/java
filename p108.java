class Student{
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
}
class Output{
    public void write(Student s) {
    }
}
class NormalOutput extends Output{
    public void write(Student s){
        String name=s.getName();
        String address=s.getAddress();
        System.out.println(name+"\t"+address);
    }
}
class TaggedOutput extends Output{
    public void write(Student s){
        String name=s.getName();
        String address=s.getAddress();
        System.out.println("<student>");
        System.out.println("\t<address>"+address+"</address>");
        System.out.println("\t<name>"+name+"</name>");
        System.out.println("</student>");
    }
}