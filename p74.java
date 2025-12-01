class Human{
    private int _height;
    private double _weight;
    private String _name;
    
    public void setHeight(int h){
        _height =h;
    }
    public void setWeight(double w){
        _weight = w;
    }
    public void setName(String n){
        _name = n;
    }
    public void show(){
        System.out.println(_name+"の身長は"+_height+"cmです");
        System.out.println(_name+"の体重は"+_weight+"Kgです");
    }
    public String getName(){
        return _name;
    }
}
class Teacher extends Human{
    private String _corse;

    public void setCourse(String c){
        _corse = c;
    }
    public String getCorse(){
        return _corse;
    }
    public void showCorse(){
        System.out.println("担当コースは"+_corse+"です");
    }
}
class test{
    public static void main(String[] args) {
        Teacher t= new Teacher();
        t.setName("五右衛門");
        t.setHeight(190);
        t.setWeight(95.0);
        t.setCourse("java");
        t.show();
        t.showCorse();
    }
}