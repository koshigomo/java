class Test{
    public static void main(String[] args) {
        Temp1 t1=new Temp1();
        t1.execute();
        Temp2 t2=new Temp2();
        t2.execute();
    }
}
class Temp1{
    public final void execute(){
        ope1();
        ope2();
        ope3();
    }
    public void ope1(){
        System.out.println("Oracleに接続");
    }
    public void ope2(){
        System.out.println("Oracleに対してSQLを実行");
    }
    public void ope3(){
        System.out.println("Oracleから切断");
    }
}
class Temp2 extends Temp1{
    public void ope1(){
        System.out.println("MySQLに接続");
    }
    public void ope2(){
        System.out.println("MySQLに対してSQLを実行");
    }
    public void ope3(){
        System.out.println("MySQLから切断");
    }    
}