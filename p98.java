class Human{
    private String _name;
    private int _height;
    private double _weight;
    public void setName(String n){
        _name=n;
    }
    public void setHeight(int h){
        _height=h;
    }
    public void setWeight(double w){
        _weight=w;
    }
    public void show(){
        System.out.println(_name+"の名前は"+_height+"cmです");
        System.out.println(_name+"の体重は"+_weight+"kgです");
    }
    public String getName(){
        return _name;
    }
}
class Teacher extends Human{
    private String _course;
    public void setCourse(String c){
        _course=c;
    }
    public String getCourse(){
        return _course;
    }
    public void showCourse(){
        super.show();
        System.out.println("担当コースは"+_course+"です");
    }
}
class Test{
    public static void main(String[] args) {
        Teacher t=new Teacher();
        t.setName("五右衛門");
        t.setHeight(190);
        t.setWeight(95);
        t.setCourse("java");
        t.show();
        t.showCourse();
    }
}