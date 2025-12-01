class Human{
    protected String _name;
    protected int _money;
    public void setName(String n){
        _name=n;
    }
    public void setMoney(int m){
        _money=m;
    }
    public void show(){
        System.out.println(_name+"の所持金は"+_money+"円です");
    }
}
class Acount extends Human{
    private int _Acount;
    public void setAcount(int a){
        _Acount=a;
    }
    public void show(){ //Humanクラスのshow()をオーバーライド
        System.out.println(_name+"の所持金は"+_money+"円です");
        System.out.println(_name+"の口座残高は"+_Acount+"円です");
    }

}
class OverrideTestTrain{
    public static void main(String[] args) {
        Acount hai=new Acount();
        hai.setName("灰原達之");
        hai.setMoney(8000);
        hai.setAcount(500000);
        hai.show();
    }
}