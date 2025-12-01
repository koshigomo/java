class Meal{
    String a,aa,aaa;
    Meal(String _a,String _aa,String _aaa){
        a=_a;
        aa=_aa;
        aaa=_aaa;
    }
    void show(String p){
        System.out.println(p+a+" "+aa+" "+aaa);
    }
}
class test{
    public static void main(String[]args){
        Meal p1=new Meal("Q","W","E");
        Meal p2=new Meal("A","S","D");
        Meal p3=new Meal("Z","X","C");

        p1.show("A");
        p2.show("B");
        p3.show("C");
    }
}