System.out.println(_name+"の身長は"+_height+"です");
        System.out.println(_name+"の体重は"+_weight+"です");
    }
}
class Student extends Human{
    private int _studentID;

    public void setStudentID(int s){
        _studentID=s;
        System.out.println(("学生IDは"+_studentID+"です"));
    }
}
class ExtendsTest{
    public static void main(String[] args) {
        Student student=new Student();

        student.setName("太郎");
        student.setHeight(167);
        student.setWeight(55.5);
        student.show();
        student.setStudentID(115);
    }
}