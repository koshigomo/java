class  StudentCounter{
    static int totalMember = 0;
    static int countMember(){
        totalMember++;
        return totalMember;
    }
    static void showTotal(){
        System.out.println("在籍数"+totalMember+"名");
    }
}
class Student{
    int number;
    String name;
    void setNumber(int n){
        number = n;
    }
    int getNumber(){
        return number;
    }
    void setName(String s){
        name = s;
    }
    String getName(){
        return name;
    }
    void showStudent(){
        System.out.println("学籍番号:"+getNumber()+"/名前"+getName());
    }
}
class StudentManager{
    public static void main(String[] args) {
        Student s1 =new Student();
        Student s2 =new Student();

        s1.setNumber(123);
        s1.setName("ハリー");
        s1.showStudent();
        StudentCounter.countMember();

        s2.setNumber(456);
        s2.setName("ロン");
        s2.showStudent();
        StudentCounter.countMember();

        StudentCounter.showTotal();
    }
}